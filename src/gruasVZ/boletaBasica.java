/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package gruasVZ;

import java.sql.*;
import javax.swing.JOptionPane;
/**
 *
 * @author laptop46
 */
public class boletaBasica {
    private int numeroBoleta;
    private String fechaHora;
    private String direccionHecho;
    private String marcaModelo;
    private String motivoPedido;
    private String anioModelo;
    private String matricula;
    private String tipoVehiculo;
    private String colorVehiculo;
    private int status;


    public boletaBasica(){
    
    }
    
    public boletaBasica(int numeroBoleta,int status){
    
    
    }
    
    
    public boletaBasica(int numeroBoleta, String fechaHora, String direccionHecho, String marcaModelo, String motivoPedido, String anioModelo, String matricula, String tipoVehiculo, String colorVehiculo, int status) {
        this.numeroBoleta = numeroBoleta;
        this.fechaHora = fechaHora;
        this.direccionHecho = direccionHecho;
        this.marcaModelo = marcaModelo;
        this.motivoPedido = motivoPedido;
        this.anioModelo = anioModelo;
        this.matricula = matricula;
        this.tipoVehiculo = tipoVehiculo;
        this.colorVehiculo = colorVehiculo;
        this.status = status;
    }
    
        public boletaBasica(String fechaHora, String direccionHecho, String marcaModelo, String motivoPedido, String anioModelo, String matricula, String tipoVehiculo, String colorVehiculo, int status) {
        
        this.fechaHora = fechaHora;
        this.direccionHecho = direccionHecho;
        this.marcaModelo = marcaModelo;
        this.motivoPedido = motivoPedido;
        this.anioModelo = anioModelo;
        this.matricula = matricula;
        this.tipoVehiculo = tipoVehiculo;
        this.colorVehiculo = colorVehiculo;
        this.status = status;
    }
    
    public int insertBoleta(){
        int numboleta=0;
        
        try{
            
            Connection con = conexion.getConnection();
            PreparedStatement ps = con.prepareStatement("insert into boleta (fechaHora, direccion, marcaModelo, motivoPedido, anioModelo, matricula, tipoVehiculo, colorVehiculo, estatus) values (?,?,?,?,?,?,?,?,?)");
            ps.setString(1, fechaHora);
            ps.setString(2, direccionHecho);
            ps.setString(3, marcaModelo);
            ps.setString(4, motivoPedido);
            ps.setString(5, anioModelo);
            ps.setString(6, matricula);
            ps.setString(7, tipoVehiculo);
            ps.setString(8, colorVehiculo);
            ps.setString(9, ""+status);
            int rows = ps.executeUpdate();
            JOptionPane.showMessageDialog(null, rows + " Registro correcto", "Información", 1);
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM boleta WHERE id = (SELECT MAX(id) FROM boleta)");
            
            if(rs.next()){
            numboleta=rs.getInt("ID");
            }else{JOptionPane.showMessageDialog(null, "No hay nada para mostrar");}
            
        }catch(SQLException e){
         JOptionPane.showMessageDialog(null, "Error "+ e);
        }
        
    return numboleta;
    }
    
    public void updStatus(){
        
        try{
        Connection con = conexion.getConnection();
        PreparedStatement ps = con.prepareStatement("UPDATE Boleta SET estatus =? where id=?");
                       
                            ps.setInt(1,getStatus() );
                            ps.setInt(2, getNumeroBoleta());
                            int rows = ps.executeUpdate();
                            
        }catch(SQLException e){ JOptionPane.showMessageDialog(null, "Error "+ e);}
    }
    
    
    
    public String getAnioModelo() {
        return anioModelo;
    }

    public void setAnioModelo(String anioModelo) {
        this.anioModelo = anioModelo;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int Status) {
        this.status = Status;
    }
       
    public int getNumeroBoleta() {
        return numeroBoleta;
    }

    public void setNumeroBoleta(int numeroBoleta) {
        this.numeroBoleta = numeroBoleta;
    }

    public String getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(String fechaHora) {
        this.fechaHora = fechaHora;
    }

    public String getDireccionHecho() {
        return direccionHecho;
    }

    public void setDireccionHecho(String direccionHecho) {
        this.direccionHecho = direccionHecho;
    }

    public String getMarcaModelo() {
        return marcaModelo;
    }

    public void setMarcaModelo(String marcaModelo) {
        this.marcaModelo = marcaModelo;
    }

    public String getMotivoPedido() {
        return motivoPedido;
    }

    public void setMotivoPedido(String motivoPedido) {
        this.motivoPedido = motivoPedido;
    }

    public String getAniomodelo() {
        return anioModelo;
    }

    public void setAniomodelo(String aniomodelo) {
        this.anioModelo = aniomodelo;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getTipoVehiculo() {
        return tipoVehiculo;
    }

    public void setTipoVehiculo(String tipoVehiculo) {
        this.tipoVehiculo = tipoVehiculo;
    }

    public String getColorVehiculo() {
        return colorVehiculo;
    }

    public void setColorVehiculo(String colorVehiculo) {
        this.colorVehiculo = colorVehiculo;
    }
    

}
