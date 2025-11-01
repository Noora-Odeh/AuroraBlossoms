/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.aurorablossoms;

/**
 *
 * @author asus
 */
public class AuroraBlossoms {

     public static void main(String[] args) {
       open opening = new open();
opening.setVisible(true);

startt s=new startt();
try
{
    for(int i =0; i<100; i++)
{
    Thread.sleep(60);
    opening.jProgressBar1.setValue(i);
}
}
catch(Exception e)
        {
           
        }
        opening.setVisible(false);
        s.setVisible(true);
        opening.dispose();
        opening.setLocationRelativeTo(null);
    }
}
