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
import javax.swing.JOptionPane;

/**
 *
 * @author laptop46
 */
public class grua {
    
    private String id,nombre,matricula,fechaMantenimiento;
    private float estimacionCosto,costo;
    private int status; // int=1: funcionando, int=2: en mantenimiento, int=3: fuera de servicio.
    
    public grua(String id, String nombre, String matricula, String fechaMantenimiento, float estimacionCosto, float costo) {
        this.id = id;
        this.nombre = nombre;
        this.matricula = matricula;
        this.fechaMantenimiento = fechaMantenimiento;
        this.estimacionCosto = estimacionCosto;
        this.costo = costo;
    }

   
    public grua(String id, String nombre, String matricula, String fechaMantenimiento, float estimacionCosto) {
        this.id = id;
        this.nombre = nombre;
        this.matricula = matricula;
        this.fechaMantenimiento = fechaMantenimiento;
        this.estimacionCosto = estimacionCosto;
    }
    public grua(){
    
    }
    
    public grua(String id, float costo){
        this.id=id;
        this.costo=costo;
    }
    
    public grua(String id, int status){
        this.id=id;
        this.status=status;
    }
    
    public grua(String id){
        this.id=id;
        
    }

    public grua(String nombre, String matricula) {
        this.nombre = nombre;
        this.matricula = matricula;
    }
    
    
    
    public void progMantenimiento(){
        
        int status; 
        
        status=2;
        float costo= 0.00f;
        try{
            Connection con = conexion.getConnection();
            Statement stmt = con.createStatement();
     
            PreparedStatement ps = con.prepareStatement("UPDATE gruas SET fecha=?, estimacion=?, costo=?, estatus=? where id=?");
            ps.setString(1, getFechaMantenimiento());
            ps.setFloat(2, getEstimacionCosto());
            ps.setFloat(3, costo);
            ps.setInt(4, status);
            ps.setString(5, getId());
 
            int rows = ps.executeUpdate();
            JOptionPane.showMessageDialog(null, rows + " Registro correcto", "Información", 1);
            

            

        }catch(SQLException e){
         JOptionPane.showMessageDialog(null, "Error "+ e);
        }
            
    }
    
    public void retirarMantenimiento(){
        try{
            Connection con = conexion.getConnection();
            PreparedStatement ps = con.prepareStatement("UPDATE gruas SET estuatus=? where id=?");
                       
            ps.setInt(1, getStatus());
            ps.setString(2, getId());
                            
            int rows = ps.executeUpdate();
                        
            if(rows>=1){
                JOptionPane.showMessageDialog(null, rows  + "Registro Actualizado", "Información", 1);
            }else{JOptionPane.showMessageDialog(null, "No existe el usuario para el reset", "Información", 1);}
                                                                                             
        }catch(SQLException e){
            JOptionPane.showMessageDialog(null, "Error" + e , "Error", 1);            
        }
    
    }
    
    public void alta(){
        int status=1; 
        String fecha="2000-12-12";
        int numId=sacarId()+1;
                
        if (numId>=0 && numId<=9){
        this.id="G0"+numId;
        }else{this.id="G"+numId;}         
                
        
        float costo= 0.00f;
        
        try{
            Connection con = conexion.getConnection();
            Statement stmt = con.createStatement();
     
            PreparedStatement ps = con.prepareStatement("INSERT INTO gruas (id, nombre, matricula, fecha, estimacion, costo, estatus) VALUES (?, ?, ?, ?, ?)");
ps.setString(1, getId()); 
ps.setString(2, getNombre()); 
ps.setString(3, getMatricula());
ps.setString(4, fecha);
ps.setFloat(5, getEstimacionCosto());
ps.setFloat(6, costo);
ps.setInt(7, status);
            
            int rows = ps.executeUpdate();
            JOptionPane.showMessageDialog(null, rows + " Registro correcto", "Información", 1);
            

            

        }catch(SQLException e){
         JOptionPane.showMessageDialog(null, "Error "+ e);
        }
    
    }
    
    
    public void baja(){
        int bajaStatus=3;
        try{
            Connection con = conexion.getConnection();
            PreparedStatement ps = con.prepareStatement("UPDATE gruas SET estuatus=? where id=?");
                       
            ps.setInt(1, bajaStatus);
            ps.setString(2, getId());
                            
            int rows = ps.executeUpdate();
                        
            if(rows>=1){
                JOptionPane.showMessageDialog(null, rows  + "Registro Actualizado", "Información", 1);
            }else{JOptionPane.showMessageDialog(null, "No existe el usuario para el reset", "Información", 1);}
                                                                                             
        }catch(SQLException e){
            JOptionPane.showMessageDialog(null, "Error" + e , "Error", 1);            
        }
    }
    
    public int sacarId(){
        int resultado=0;
        try{
            Connection con = conexion.getConnection();
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM gruas WHERE id = (SELECT MAX(id) FROM gruas)");
            
            if(rs.next()){
            resultado=rs.getInt("ID");
            }else{JOptionPane.showMessageDialog(null, "No hay nada para mostrar");}
        }catch(SQLException e){
            JOptionPane.showMessageDialog(null, "Error "+ e);
        }
        
          
        return resultado;
    }
    
    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }       
        
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombreGrúa) {
        this.nombre = nombreGrúa;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getFechaMantenimiento() {
        return fechaMantenimiento;
    }

    public void setFechaMantenimiento(String fechaMantenimiento) {
        this.fechaMantenimiento = fechaMantenimiento;
    }

    public float getEstimacionCosto() {
        return estimacionCosto;
    }

    public void setEstimacionCosto(float estimacionCosto) {
        this.estimacionCosto = estimacionCosto;
    }

    public float getCosto() {
        return costo;
    }

    public void setCosto(float costo) {
        this.costo = costo;
    }
    
    
    
    
}
