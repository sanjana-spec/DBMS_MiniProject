/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package in.ac.dbms.project;

/**
 *
 * @author user
 */
public class Product {
    private int PID;
    private String PName;
    private String Descp;
    private double Price;

    public Product(int PID, String PName, String Descp, double Price) {
        this.PID = PID;
        this.PName = PName;
        this.Descp = Descp;
        this.Price = Price;
    }

    public int getPID() {
        return PID;
    }

    public void setPID(int PID) {
        this.PID = PID;
    }

    public String getPName() {
        return PName;
    }

    public void setPName(String PName) {
        this.PName = PName;
    }

    public void setDescp(String Descp) {
        this.Descp = Descp;
    }

    public String getDescp() {
        return Descp;
    }
    

    public double getPrice() {
        return Price;
    }

    public void setPrice(double Price) {
        this.Price = Price;
    }

    @Override
    public String toString() {
        return "Product{" + "PID=" + PID + ", PName=" + PName + ", Descp=" + Descp + ", Price=" + Price + '}';
    }
    
}
