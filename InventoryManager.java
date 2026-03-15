import java.sql.*;


public class InventoryManager {

    // feature low stock indicator
    public void checkLowStock(){
        String query = "select * from inventory where stock_quantity <= 2";

        try(Connection conn = DatabaseConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query))
            {
                boolean hasLowStock = false;
                System.out.println("\n || LOW STOCK ALERT ||");

                while(rs.next()){
                    hasLowStock = true;
                    String name = rs.getString("item_name");
                    int stock = rs.getInt("stock_quantity");
                    System.out.println("Only " + stock + " left of " + name + "!");
                }

                if(!hasLowStock){
                    System.out.println("all the items are in stock.");
                }
                System.out.println("----------------------\n");
            }
            catch(SQLException e){
                e.printStackTrace();
            }
    }

    //veiw the inventory
    public void viewInventory(){
        String query = "select * from inventory";
        try(Connection conn = DatabaseConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query)){

            System.out.println("\n Current Inventory.. ");

            while(rs.next()){
                JewelleryItem item = new JewelleryItem(
                    rs.getInt("item_id"),
                    rs.getString("item_name"),
                    rs.getString("category"),
                    rs.getDouble("weight_grams"),
                    rs.getDouble("price_inr"),
                    rs.getInt("stock_quantity"),
                    rs.getString("origin")
                ); 
                System.out.println(item);
            }
            System.out.println("-----------\n");
            }
            catch(SQLException e){
                System.out.println("ERROR fetching the inventory");
                e.printStackTrace();
            }
    }

    // feature to add new item in the table
    public void addNewItem(JewelleryItem item){
        // we use ? as a placeholder to prevent sql injection hacking
        String query = "insert into inventory (item_name , category, weight_grams, price_inr , stock_quantity , origin) values (? , ? , ? , ? , ? , ?)";

        // using the prepared stmt to insert variables into the sql string
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            // giving the actual values to the ?
            pstmt.setString(1, item.getName());
            pstmt.setString(2, item.getCategory());
            pstmt.setDouble(3, item.getWeightGrams());
            pstmt.setDouble(4, item.getPrice());
            pstmt.setInt(5, item.getStockQuantity());
            pstmt.setString(6, item.getOrigin());

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println(" Successfully added " + item.getName() + " to the table!");
            }
        }
        catch(SQLException e ){
            System.out.println("Error adding new item!");
            e.printStackTrace();
        }
    }

    // live rate calculator feature
    public void calculateLiveValue(double goldRatePerGram, double silverRatePerGram) {
        String query = "SELECT item_name, category, weight_grams FROM inventory";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            
            System.out.println("\n LIVE INVENTORY VALUATION ");
            while (rs.next()) {
                String name = rs.getString("item_name");
                double weight = rs.getDouble("weight_grams");
                double liveValue = 0;
                
                // Check if the item is Gold or Silver to apply the right rate
                if (name.toLowerCase().contains("gold")) {
                    liveValue = weight * goldRatePerGram;
                    System.out.printf("%s (Gold, %.2fg): Live Value = ₹%.2f\n", name, weight, liveValue);
                } else if (name.toLowerCase().contains("silver")) {
                    liveValue = weight * silverRatePerGram;
                    System.out.printf("%s (Silver, %.2fg): Live Value = ₹%.2f\n", name, weight, liveValue);
                }
            }
            System.out.println("-----------------------\n");
            
        } catch (SQLException e) {
            System.out.println("Error calculating live rates!");
            e.printStackTrace();
        }
    }

    // feature ledger keeping sales history
    public void processSale(int itemId , int quantitySold , double sellingPrice){
        String checkStockQuery = "select item_name , price_inr , stock_quantity from inventory where item_id = ?";
        String updateStockQuery = "update inventory set stock_quantity = stock_quantity - ? where item_id = ?";
        String insertLedgerQuery = "insert into sales_ledger (item_id, quantity_sold , total_price) values (? , ? , ?)";

        try(Connection conn = DatabaseConnection.getConnection()) {

            conn.setAutoCommit(false); // auto save off because if sys crashes and 
            // stock gets updated but ledger recipt not created then there is inconsistency so we have to rollback.

            try(PreparedStatement checkStmt = conn.prepareStatement(checkStockQuery);
                PreparedStatement updateStmt = conn.prepareStatement(updateStockQuery);
                PreparedStatement insertStmt = conn.prepareStatement(insertLedgerQuery)){
                    
                    //check enough stock or not
                    checkStmt.setInt(1,itemId);
                    ResultSet rs = checkStmt.executeQuery();

                    if(rs.next()){
                        String name = rs.getString("item_name");
                        //double price = rs.getDouble("price_inr");
                        int currentStock = rs.getInt("stock_quantity");

                        if(currentStock >= quantitySold){
                            double totalPrice = sellingPrice * quantitySold;

                            // Deduct from Inventory
                            updateStmt.setInt(1, quantitySold);
                            updateStmt.setInt(2, itemId);
                            updateStmt.executeUpdate();

                            // Add to Sales Ledger
                            insertStmt.setInt(1, itemId);
                            insertStmt.setInt(2, quantitySold);
                            insertStmt.setDouble(3, totalPrice);
                            insertStmt.executeUpdate();

                            //success hua toh commit 
                            conn.commit();
                            System.out.println("sale successfull Sold "+ quantitySold + "x " + name + " for ₹" + totalPrice);
                            System.out.println("sale Ledger updated");
                        }
                        else {
                                System.out.println("Not enough stock! Only " + currentStock + " left in inventory.");
                            }
                    }
                    else{
                            System.out.println("Error: Item ID not found in database.");
                        }
            }
            catch(SQLException ex){
            //crash rollback krna hai
            conn.rollback();
            System.out.println("Error during sale. Transaction rolled back");
                ex.printStackTrace();
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
