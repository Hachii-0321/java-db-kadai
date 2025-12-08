package kadai_010;

import java.sql.*;

public class Score_Chapter10 {
    public static void main(String[] args) {
        Connection con = null;
        Statement statment = null;

        try {
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/challenge_java", "root", "Hatta-0321");
            System.out.println( "データベース接続成功：" + con );

            statment = con.createStatement();
            String sql = "UPDATE scores SET score_math = 95, score_english = 80 WHERE id = 5;";
            System.out.println("レコード更新を実行します");
            int rowCnt = statment.executeUpdate(sql);
            System.out.println(rowCnt + "件のレコードが更新されました");

            sql = "SELECT * FROM scores ORDER BY score_math DESC, score_english DESC;";
            ResultSet result = statment.executeQuery(sql);
            System.out.println("数学・英語の点数が高い順に並べ替えました");
            while(result.next()) {
                int id = result.getInt("id");
                String name = result.getString("name");
                int score_math = result.getInt("score_math");
                int score_english = result.getInt("score_english");
                System.out.println(result.getRow() + "件目：生徒ID=" + id + "/氏名=" + name + "/数学=" + score_math + "/英語" + score_english);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            if (con != null) {
                try {
                    con.close();
                } catch (SQLException ignore) {}
            }
            if (statment != null) {
                try {
                    statment.close();
                } catch (SQLException ignore) {}
            }
        }
    }
}
