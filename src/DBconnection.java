import java.sql.DriverManager;
import java.sql.Connection;

public class DBconnection {
    private static String url= "jdbc:mysql://localhost:3306/quiz_compition";
    private static String user="root";
    private static String pass="Deepak@123";


    public static Connection getConnection(){
        Connection con=null;
        try{
            con=DriverManager.getConnection(url,user,pass);
            System.out.println("Database Connection Sucessfully");

        }catch(Exception e){
            System.out.println("Connection Failed!");
            e.printStackTrace();
        }
        return con;
    }
}
