/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gUI;

import javax.swing.*;


/**
 *
 * @author laptop46
 */
public class base extends JFrame {   
    
    
    public void baseGui() {
        JPanel panPrincipal = new javax.swing.JPanel();
        JPanel panLateral = new javax.swing.JPanel();
        JPanel panImagen = new javax.swing.JPanel();
        JLabel labImage = new javax.swing.JLabel();
        JPanel panContenido = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        panPrincipal.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        panLateral.setBackground(new java.awt.Color(255, 102, 102));

        javax.swing.GroupLayout panLateralLayout = new javax.swing.GroupLayout(panLateral);
        panLateral.setLayout(panLateralLayout);
        panLateralLayout.setHorizontalGroup(
            panLateralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 270, Short.MAX_VALUE)
        );
        panLateralLayout.setVerticalGroup(
            panLateralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 600, Short.MAX_VALUE)
        );

        panPrincipal.add(panLateral, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 0, 270, 600));

        panImagen.setBackground(new java.awt.Color(255, 255, 255));
        panImagen.setForeground(new java.awt.Color(255, 255, 255));

        labImage.setBackground(new java.awt.Color(204, 204, 204));
        labImage.setForeground(new java.awt.Color(255, 255, 255));
        labImage.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/Logo.png"))); // NOI18N

        javax.swing.GroupLayout panImagenLayout = new javax.swing.GroupLayout(panImagen);
        panImagen.setLayout(panImagenLayout);
        panImagenLayout.setHorizontalGroup(
            panImagenLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panImagenLayout.createSequentialGroup()
                .addGap(68, 68, 68)
                .addComponent(labImage, javax.swing.GroupLayout.DEFAULT_SIZE, 566, Short.MAX_VALUE)
                .addContainerGap())
        );
        panImagenLayout.setVerticalGroup(
            panImagenLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panImagenLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(labImage, javax.swing.GroupLayout.PREFERRED_SIZE, 313, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        panPrincipal.add(panImagen, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 640, 300));

        javax.swing.GroupLayout panContenidoLayout = new javax.swing.GroupLayout(panContenido);
        panContenido.setLayout(panContenidoLayout);
        panContenidoLayout.setHorizontalGroup(
            panContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 640, Short.MAX_VALUE)
        );
        panContenidoLayout.setVerticalGroup(
            panContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        panPrincipal.add(panContenido, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 300, 640, 300));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panPrincipal, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panPrincipal, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();




    }
    
    
    
    
}
