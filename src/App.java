import java.sql.Connection;

import config.DatabaseConfig;

public class App {
    public static void main(String[] args) throws Exception {
        Connection db = null;

        try{
            db = connectToDB();
        }catch(Exception e){
            System.out.println("Databasefejl!");
        } finally {
            if (db != null) {
                db.close();
            }
        }
    }

    private static Connection connectToDB() {
        try {
            return DatabaseConfig.getConnection();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
