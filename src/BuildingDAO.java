import java.sql.*; //all the classes and interfaces from the java.sql package

public class BuildingDAO {

    public void listBuildings() {
        try {
            Connection c = DatabaseConnection.get();  // open DB
            ResultSet r = c.createStatement().executeQuery("SELECT * FROM building");  // create a simple SQL runner + get rows back
            while (r.next()) {
                System.out.printf("%d: %s [%s] - %s (Floors: %d, Rooms: %d)%n",
                        r.getInt(1), r.getString(2), r.getString(3), //id  name   code
                        r.getString(4), r.getInt(5), r.getInt(6));  //street floors total rooms
            }
            c.close();
        } catch (SQLException e) { System.out.println(e.getMessage()); }   //show short error
    }

    public void insertBuilding(String name, String code, String street, Integer floors, Integer rooms) {
        try {
            Connection c = DatabaseConnection.get();
            PreparedStatement p = c.prepareStatement("INSERT INTO building VALUES (NULL,?,?,?,?,?)"); //prevents SQL injection
            p.setString(1, name);
            p.setString(2, code);
            p.setString(3, street);
            if(floors==null){p.setNull(4,Types.INTEGER);}
                    else{p.setInt(4,floors);}
            p.setInt(5, rooms);
            p.executeUpdate();  // run INSERT
            System.out.println("Building added.");
            c.close();
        } catch (SQLException e) { System.out.println(e.getMessage()); }
    }

    public void deleteBuilding(int id) {
        try {
            Connection c = DatabaseConnection.get();
            PreparedStatement p = c.prepareStatement("DELETE FROM building WHERE id=?"); //Prepare the SQL statement with a ? placeholder
            p.setInt(1, id); // Fill the placeholder with the actual ID from the method argument
            System.out.println(p.executeUpdate() > 0 ? "Building deleted." : "No building with that ID.");
            c.close();
        } catch (SQLException e) { System.out.println(e.getMessage()); }
    }
}
