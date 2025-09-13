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
public class gruaHistorial{
    private int id;
    private String nombreGrua;
    private String matriculaGrua;
    private String fechaPMantenimiento;
    private float estimacionCosto;
    private String fechaEstEntrega;
    private String fechaEntrega;
    private float costo;

    public gruaHistorial(String nombreGrua, String matriculaGrua, String fechaPMantenimiento, float estimacionCosto, String fechaEstEntrega, String fechaEntrega, float costo) {
        this.nombreGrua = nombreGrua;
        this.matriculaGrua = matriculaGrua;
        this.fechaPMantenimiento = fechaPMantenimiento;
        this.estimacionCosto = estimacionCosto;
        this.fechaEstEntrega = fechaEstEntrega;
        this.fechaEntrega = fechaEntrega;
        this.costo = costo;
    }

    
    public gruaHistorial(){
    
    }

    public gruaHistorial(int id, String nombreGrua, String matriculaGrua, String fechaPMantenimiento, float estimacionCosto, String fechaEstEntrega, String fechaEntrega, float costo) {
        this.id = id;
        this.nombreGrua = nombreGrua;
        this.fechaPMantenimiento = fechaPMantenimiento;
        this.estimacionCosto = estimacionCosto;
        this.fechaEstEntrega = fechaEstEntrega;
        this.fechaEntrega = fechaEntrega;
        this.costo = costo;
    }
    
    public void guardarHistorial(){
        
        try{
            
            Connection con = conexion.getConnection();
            PreparedStatement ps = con.prepareStatement("insert into historialGruas (nombreGrua, matriculaGrua, fechaPMantenimiento, estimacionCosto, fechaEstEntrega, fechaEntrega, Costo) values (?,?,?,?,?,?,?)");
            ps.setString(1, nombreGrua);
            ps.setString(2, matriculaGrua);
            ps.setString(3, fechaPMantenimiento);
            ps.setFloat(4, estimacionCosto);
            ps.setString(5, fechaEstEntrega);
            ps.setString(6, fechaEntrega);
            ps.setFloat(7, costo);

            int rows = ps.executeUpdate();
            JOptionPane.showMessageDialog(null, rows + " Registro correcto", "Información", 1);
            
                       
        }catch(SQLException e){
         JOptionPane.showMessageDialog(null, "Error "+ e);
        }
    
    }
}
