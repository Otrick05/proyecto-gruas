/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gruasVZ;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Set;
import javax.swing.JOptionPane;

/**
 *
 * @author laptop46
 */
public class boletaDetalle extends boletaBasica {
    private String lugarDeposito;
    private int inventario;
    private String patrulla;
    private String nombreSeguro;
    private String ajustadorSeguro;
    private float montoBoleta;
    private String fechaHoraDep;

    public boletaDetalle(int numeroBoleta, String fechaHora, String direccionHecho, String marcaModelo, String motivoPedido, String anioModelo, String matricula, String tipoVehiculo, String colorVehiculo, int status, int inventario, String patrulla, String nombreSeguro, String ajustadorSeguro, float montoBoleta, String lugarDeposito) {
        super(numeroBoleta, fechaHora, direccionHecho, marcaModelo, motivoPedido, anioModelo, matricula, tipoVehiculo, colorVehiculo,status);
        this.inventario = inventario;
        this.patrulla = patrulla;
        this.nombreSeguro = nombreSeguro;
        this.ajustadorSeguro = ajustadorSeguro;
        this.montoBoleta = montoBoleta;
    }

    public boletaDetalle(){
        
    
    }
    
    public boletaDetalle(int numeroBoleta, String fechaHora, String direccionHecho, String marcaModelo, String motivoPedido, String anioModelo, String matricula, String tipoVehiculo, String colorVehiculo, int status){
        super(numeroBoleta, fechaHora, direccionHecho, marcaModelo, motivoPedido, anioModelo, matricula, tipoVehiculo, colorVehiculo,status);
    }
    
    public boletaDetalle(int inventario, String patrulla, String nombreSeguro, String ajustadorSeguro, float montoBoleta, String lugarDeposito, String fechaHoraDep){
        this.inventario = inventario;
        this.patrulla = patrulla;
        this.nombreSeguro = nombreSeguro;
        this.ajustadorSeguro = ajustadorSeguro;
        this.montoBoleta = montoBoleta;
        this.lugarDeposito = lugarDeposito;
        this.fechaHoraDep = fechaHoraDep;
    }
    
    public boolean buscarXMatri(String matricula){
        boolean resultado=false;
        int status=1;
    try{
            Connection con = conexion.getConnection();
            ResultSet rs;
          
            PreparedStatement ps = con.prepareStatement("select ID from Boleta where matricula=? and estatus=?");
            ps.setString(1, matricula);
            ps.setInt(2, status);
            rs= ps.executeQuery();
            if (rs.next() == true){
            setNumeroBoleta(rs.getInt("ID"));

            resultado=true;
            }else {JOptionPane.showMessageDialog (null, "No existe la Matrícula");}


        }catch(SQLException e){
         JOptionPane.showMessageDialog(null, "Error "+ e);
        }
     
        
        
        
        return resultado;
    }
   public boolean buscarXBoleta(int boleta){
     boolean resultado=false;
     int status=1;    
     
        try{
            Connection con = conexion.getConnection();
            ResultSet rs;
            /*
           */ 
        PreparedStatement ps = con.prepareStatement("select matricula, fechaHora from Boleta where ID=? and estatus=?");
            ps.setInt(1, boleta);
            ps.setInt(2, status);
            rs= ps.executeQuery();
            if (rs.next() == true){
           /* 
            */
           setMatricula(rs.getString("matricula"));
           
           resultado=true;
           
            }else {JOptionPane.showMessageDialog (null, "No existe la Boleta");}


        }catch(SQLException e){
         JOptionPane.showMessageDialog(null, "Error "+ e);
        }
     return resultado;
    }

    public String getFechaHoraDep() {
        return fechaHoraDep;
    }

    public void setFechaHoraDep(String fechaHoraDep) {
        this.fechaHoraDep = fechaHoraDep;
    }
    
      
    public String getLugarDeposito() {
        return lugarDeposito;
    }

    public void setLugarDeposito(String lugarDeposito) {
        this.lugarDeposito = lugarDeposito;
    }


    public int getInventario() {
        return inventario;
    }

    public void setInventario(int inventario) {
        this.inventario = inventario;
    }

    public String getPatrulla() {
        return patrulla;
    }

    public void setPatrulla(String patrulla) {
        this.patrulla = patrulla;
    }

    public String getNombreSeguro() {
        return nombreSeguro;
    }

    public void setNombreSeguro(String nombreSeguro) {
        this.nombreSeguro = nombreSeguro;
    }

    public String getAjustadorSeguro() {
        return ajustadorSeguro;
    }

    public void setAjustadorSeguro(String ajustadorSeguro) {
        this.ajustadorSeguro = ajustadorSeguro;
    }

    public float getMontoBoleta() {
        return montoBoleta;
    }

    public void setMontoBoleta(float montoBoleta) {
        this.montoBoleta = montoBoleta;
    }


    public void cargarBoletaBase(int boleta){

        setNumeroBoleta( boleta);
        int valor =1;
        try{
            
            Connection con = conexion.getConnection();
            ResultSet rs;
            PreparedStatement ps = con.prepareStatement("select fechaHora, direccion, marcaModelo, motivoPedido, anioModelo, matricula, tipoVehiculo, colorVehiculo FROM Boleta where ID=? and estatus=?");
            ps.setInt(1, boleta);
            ps.setInt(2, valor);
            rs= ps.executeQuery();
            
            while(rs.next()){
            setFechaHora(rs.getString("fechaHora"));
            setDireccionHecho(rs.getString("direccion"));
            setMarcaModelo(rs.getString("marcaModelo"));
            setMotivoPedido(rs.getString("motivoPedido"));
            setAnioModelo(rs.getString("anioModelo"));
            setMatricula(rs.getString("matricula"));
            setTipoVehiculo(rs.getString("tipoVehiculo"));
            setColorVehiculo(rs.getString("colorVehiculo"));
            }
            
        }catch(SQLException e){
            JOptionPane.showMessageDialog(null, "Error" + e);
        }
        
          
        
        

    }
    @Override
    public int insertBoleta(){
    int retorno=0;
    try{
            Connection con = conexion.getConnection();
            PreparedStatement ps = con.prepareStatement("insert into boletaDetalle (ID, fechaHora, direccion, marcaModelo, motivoPedido, anioModelo, matricula, tipoVehiculo, colorVehiculo, estatus, inventario, patrulla, nombreSeguro, ajustadorSeguro, montoBoleta, lugarDeposito, fechaHoraDep ) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)");
            ps.setInt(1, getNumeroBoleta());
            ps.setString(2, getFechaHora());
            ps.setString(3, getDireccionHecho());
            ps.setString(4, getMarcaModelo());
            ps.setString(5, getMotivoPedido());
            ps.setString(6, getAnioModelo());
            ps.setString(7, getMatricula());
            ps.setString(8, getTipoVehiculo());
            ps.setString(9, getColorVehiculo());
            ps.setInt(10, getStatus());
            ps.setInt(11, getInventario());
            ps.setString(12, getPatrulla());           
            ps.setString(13, getNombreSeguro());
            ps.setString(14, getAjustadorSeguro());
            ps.setFloat(15, getMontoBoleta());
            ps.setString(16, getLugarDeposito());
            ps.setString(17, getFechaHoraDep());
            
            int rows = ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "rows "+ rows + "Registro correcto", "Información", 1);
          }catch(SQLException e){
         JOptionPane.showMessageDialog(null, "Error "+ e);
        }
    
    
    return retorno;        
    }
          

    
        public boolean buscarXMatriP(String matricula){
        boolean resultado=false;
        int status=2;
        
    try{
            Connection con = conexion.getConnection();
            ResultSet rs;
          
            PreparedStatement ps = con.prepareStatement("select ID, inventario, marcaModelo, motivoPedido, lugarDeposito, montoBoleta from boletaDetalle where matricula=? and estatus=?");
            ps.setString(1, matricula);
            ps.setInt(2, status);
            rs= ps.executeQuery();
            if (rs.next() == true){
            setNumeroBoleta(rs.getInt("ID"));
            setInventario(rs.getInt("inventario"));
            setMarcaModelo(rs.getString("marcaModelo"));
            setMotivoPedido(rs.getString("motivoPedido"));
            setLugarDeposito(rs.getString("lugarDeposito"));
            setMontoBoleta(rs.getFloat("montoBoleta"));
            resultado=true;
            }else {JOptionPane.showMessageDialog (null, "No existe la Matrícula");}


        }catch(SQLException e){
         JOptionPane.showMessageDialog(null, "Error "+ e);
        }
     
        
        
        
        return resultado;
    }
   public boolean buscarXBoletaP(int boleta){
     boolean resultado=false;
     int status=2;    
    
        try{
            Connection con = conexion.getConnection();
            ResultSet rs;
            /*
           */ 
            PreparedStatement ps = con.prepareStatement("select matricula,inventario, marcaModelo, motivoPedido, lugarDeposito, montoBoleta from boletaDetalle where ID=? and estatus=?");
            ps.setInt(1, boleta);
            ps.setInt(2, status);
            rs= ps.executeQuery();
            if (rs.next() == true){
           /* 
            */
            setMatricula(rs.getString("matricula"));
            setInventario(rs.getInt("inventario"));
            setMarcaModelo(rs.getString("marcaModelo"));
            setMotivoPedido(rs.getString("motivoPedido"));
            setLugarDeposito(rs.getString("lugarDeposito"));
            setMontoBoleta(rs.getFloat("montoBoleta"));
           
           resultado=true;
           
            }else {JOptionPane.showMessageDialog (null, "No existe la Boleta");}


        }catch(SQLException e){
         JOptionPane.showMessageDialog(null, "Error "+ e);
        }
     return resultado;
    }
    public void pagar(int boleta){
        int status=2;
        
        try{
           Connection con = conexion.getConnection();
           ResultSet rs;
            /*
           */ 
           PreparedStatement ps = con.prepareStatement("UPDATE boletaDetalle SET estatus=3 where ID=? and estatus=?");
           ps.setInt(1, boleta);
           ps.setInt(2, status);
           rs= ps.executeQuery();
           
           if (rs.next() == true){
           /* 
            */

           JOptionPane.showMessageDialog (null, "Boleta pagada!! ");
           
           
           
            }else {JOptionPane.showMessageDialog (null, "Algo ha salido mal =( ");}


        }catch(SQLException e){
         JOptionPane.showMessageDialog(null, "Error "+ e);
        }
        
    
    }
}
