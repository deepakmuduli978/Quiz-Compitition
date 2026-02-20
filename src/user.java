import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.util.Scanner;

import com.mysql.cj.jdbc.result.ResultSetFactory;


public class user{

         Connection con=DBconnection.getConnection();
    public static  Scanner sc=new Scanner(System.in);

     public void registration() {
        String sql="insert into users(id,name,email,password) values (?,?,?,?)";
        try{
            PreparedStatement ps=con.prepareStatement(sql);
            System.out.println("Enter your id:");
            int id=sc.nextInt();
            sc.nextLine();
            System.out.println("Enter your name:");
            String name=sc.nextLine();
            System.out.println("Enter your email id:");
            String email=sc.nextLine();
            System.out.println("Enter your password:");
            String pass=sc.nextLine();

            ps.setInt(1,id);
            ps.setString(2,name);
            ps.setString(3,email);
            ps.setString(4,pass);
            int row=ps.executeUpdate();
            System.out.println(row+" user is logged in sucessfully");
          
        }catch(Exception e){
            System.out.println("User login faild");
            e.printStackTrace();
        }
    }

    public void register(){
        user u=new user();
        System.out.println("Enter \n1:Login\n2:Registration\n");
        int n=sc.nextInt();
        
        switch(n){
            case 1:u.login();
            break;
            case 2:u.registration();
            break;
            default:
                System.out.println("Invalid Choice!");
            break;
        }
    }
    
    public void login(){
        String show="select * from users where id=? and password=?";
      
        
        try{
        PreparedStatement pss=con.prepareStatement(show);
      


        System.out.println("Enter your User id:");
        int uid=sc.nextInt();
        sc.nextLine();
        System.out.println("Enter your password:");
        String pass=sc.nextLine();
        pss.setInt(1,uid);
        pss.setString(2,pass);
        
        ResultSet rs=pss.executeQuery();

        if(rs.next()&&rs.getInt("id")==(uid)&&rs.getString("password").equals(pass)){
            questions q=new questions();
            System.out.println("Login Sucessfully.");
            q.exam(uid);
         
        }else{
            System.out.println("Invalid password or email id.");
        }


    }catch(Exception e){
        System.out.println("Login process unsucessful");
        e.printStackTrace();
    }

    }
}
