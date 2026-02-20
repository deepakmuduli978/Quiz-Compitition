import java.util.Scanner;
import com.mysql.cj.jdbc.PreparedStatementWrapper;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class questions {
        Connection con=DBconnection.getConnection();
        static Scanner sc=new Scanner(System.in);

    public void addquestion(){
        String sql="insert into question(question,option1,option2,option3,option4,correct_option) values (?,?,?,?,?,?)";
        try{
       
         con.setAutoCommit(false);
        PreparedStatement ps=con.prepareStatement(sql);
        System.out.println("Enter the number of question do you want to insert:");
        int n=sc.nextInt();
        sc.nextLine();
        for(int i=0;i<n;i++){
        System.out.println("Enter your Question:");
        String que=sc.nextLine();
        System.out.println("Option1:");
        String op1=sc.nextLine();
        System.out.println("Option2:");
        String op2=sc.nextLine();
        System.out.println("Option3:");
        String op3=sc.nextLine();
        System.out.println("Option4:");
        String op4=sc.nextLine();
        System.out.println("Correct_option:");
        int ans=sc.nextInt();
        sc.nextLine();

        ps.setString(1,que);
        ps.setString(2,op1);
        ps.setString(3,op2);
        ps.setString(4,op3);
        ps.setString(5,op4);
        ps.setInt(6,ans);
        ps.addBatch();
        }
        int row[]=ps.executeBatch();
        con.commit();
        System.out.println(row.length+" Questions added Sucessfully.");

        }catch(Exception e){
            System.out.println("Questions are not added Sucessfully!");
            e.printStackTrace();
        }
    }

    public void exam(int uid){
        String showq="select * from question";
        try{
           
        PreparedStatement pss=con.prepareStatement(showq);
        ResultSet rss=pss.executeQuery();
        int score=0;

        while(rss.next()){
            System.out.println(rss.getInt("id")+" "+rss.getString("question"));
            System.out.println("1"+rss.getString("option1"));
            System.out.println("2"+rss.getString("option2"));
            System.out.println("3"+rss.getString("option3"));
            System.out.println("4"+rss.getString("option4"));
            System.out.println("Enter Correct option:");
            int cor=sc.nextInt();
            if(cor==rss.getInt("correct_option")){
               score++;
            }
        }
        if(score>0){
            System.out.println("Your final score is:"+score);

            String insertScore="insert into score(User_id,Score)values(?,?)";
            PreparedStatement inssc=con.prepareStatement(insertScore);
            inssc.setInt(1,uid);
            inssc.setInt(2,score);
            inssc.executeUpdate();
            System.out.println("Score Saved Sucessfully.");
        }else{
            System.out.println("You are not attempt the question or you secured 0 mark");
        }

        }catch(Exception e){
            e.printStackTrace();
        }

        }

    }
    

