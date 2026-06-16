import java.sql.*;

public class InsertAccess {

    Connection con = null;

    // ==================================================
    //  CONNECT USING UCANACCESS
    // ==================================================
    private Connection makeConnection() throws ClassNotFoundException, SQLException {

        // تحميل الدرايفر الخاص بـ UCanAccess
        Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");

        // مسار قاعدة البيانات
        // عدل هذا السطر إذا كان ملفك في مكان آخر
        String url = "jdbc:ucanaccess://C:/Users/Abdal/Documents/emp.accdb";

        return DriverManager.getConnection(url);
    }

    // ==================================================
    //  INSERT 1000 ROWS INTO ACCESS TABLE (emp)
    // ==================================================
    public void insert1000() throws SQLException {

        String sql = "INSERT INTO emp (id, [first name], pay, hour, salary) VALUES (?, ?, ?, ?, ?)";
        PreparedStatement prep = con.prepareStatement(sql);

        for (int i = 1; i <= 1000; i++) {

            // تعبئة الحقول
            prep.setInt(1, i);                         // id
            prep.setString(2, "User" + i);             // first name
            prep.setInt(3, (i % 50) + 1);              // pay
            prep.setInt(4, (i % 40) + 1);              // hour
            prep.setInt(5, ((i % 50) + 1) * ((i % 40) + 1));  // salary = pay * hour

            prep.executeUpdate();   // تنفيذ الإدخال
        }

        System.out.println("✔ تم إدخال 1000 سجل داخل جدول emp بنجاح!");
    }

    // ==================================================
    //  CONSTRUCTOR
    // ==================================================
    public InsertAccess() throws ClassNotFoundException, SQLException {

        con = makeConnection();
        con.setAutoCommit(false);   // أسرع بكثير من AutoCommit true

        insert1000();               // استدعاء دالة الإدخال

        con.commit();               // حفظ التغييرات

        System.out.println("\n✔✔ ALL DONE — DATA INSERTED SUCCESSFULLY ✔✔");
    }

    // ==================================================
    //  MAIN METHOD
    // ==================================================
    public static void main(String[] args) throws ClassNotFoundException, SQLException {
        new InsertAccess();
    }
}
