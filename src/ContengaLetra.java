import java.sql.*;
import java.util.Scanner;

public class ContengaLetra {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String url = "jdbc:oracle:thin:@localhost:1521:XE";
        String usuario = "RIBERA";
        String password = "ribera";

        try (Connection conexion = DriverManager.getConnection(url, usuario, password)) {

            System.out.println("Que letra quieres que contenga");
            String letra  = sc.nextLine();

            //utilizamos LIKE para buscar
            String sql = "SELECT * FROM EMPLEADOEJEMPLO WHERE nombre LIKE ?";
            PreparedStatement ps = conexion.prepareStatement(sql);

            ps.setString(1, "%" +letra+"%"); //ponemos aqui los % no en la consulta, importante poner 2 para que nos busque los nombre con esa letra contenida

            //Mostramos el resultado mediante un ResulSet
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                int id = rs.getInt("id");
                String nombre  = rs.getString("nombre");
                int salario = rs.getInt("salario");

                System.out.println("ID: "+id + " Nombre: "+nombre + " Salario: "+salario);
            }

        } catch (SQLException e) {
            System.out.println("Error al añadir a la tabla" + e.getMessage());
        }
    }
}