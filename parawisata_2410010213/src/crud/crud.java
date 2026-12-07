package crud;
//import java.sql.Connection;
//import java.sql.Driver;
//import java.sql.DriverManager;
//import java.sql.SQLException;
//import java.sql.PreparedStatement;
//import java.sql.Statement;
//import java.sql.ResultSet;
import java.sql.*;
import javax.swing.JOptionPane;
/**
 *
 * @author Mahasiswa
 */
public class crud {
    
    private String username ="root";
    private String password ="";
    private String urlDatabase ="jdbc:mysql://localhost:3306/parawisata";
    public Connection koneksidb;
    public String VAR_NAMA,VAR_LOKASI,VAR_HARGA,VAR_TAHUN=null;
    public boolean DUPLIKASIDATA=false;
    
    public crud(){
        try {
             //Driver driverku = new com.mysql.cj.jdbc.Driver();
            Driver driverku = new com.mysql.cj.jdbc.Driver();
            DriverManager.registerDriver(driverku);
            this.koneksidb = DriverManager.getConnection(this.urlDatabase, this.username, this.password);
            System.out.print("database terkoneksi");
        } catch (SQLException e) {
            String msg = (e.getMessage() != null) ? e.getMessage() : e.toString();
    JOptionPane.showMessageDialog(null, msg);
        }
    }
    
    public crud(String username, String password){
          try {
            //Driver driverku = new com.mysql.cj.jdbc.Driver();
            Driver driverku = new com.mysql.cj.jdbc.Driver();
            DriverManager.registerDriver(driverku);
            this.koneksidb = DriverManager.getConnection(this.urlDatabase, username, password);
            System.out.print("database terkoneksi");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
    }
    
    public void saveWisata(String kode,String nama,String lokasi,int harga,int tahun){
        try {
            String sql ="INSERT INTO wisata (KodeWisata,NamaWisata,lokasi,harga,tahun) value"+
                    "('"+kode+"', '"+nama+"', '"+lokasi+"', '"+harga+"','"+tahun+"')";
            Statement stm = this.koneksidb.createStatement();
            stm.execute(sql);
            
        } catch (Exception e) {
        }
    }
    
    public void simpanWisata(String kode,String nama,String lokasi,int harga,int tahun){
        
        try {
            String sqlSimpan ="insert into wisata (KodeWisata,NamaWisata,lokasi,harga,tahun)"
                    + "value(?,?,?,?,?)";
            
            String duplikasi="SELECT*FROM wisata WHERE KodeWisata=?";
            
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, kode);//001
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()){
                this.VAR_NAMA=data.getString("NamaWisata");
                this.VAR_LOKASI=data.getString("lokasi");
                this.VAR_HARGA=data.getString("harga");
                this.VAR_TAHUN=data.getString("tahun");
                this.DUPLIKASIDATA=true;
                JOptionPane.showMessageDialog(null, "Data duplikasi bro");  
            }else{
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setString(1, kode);
                perintah.setString(2, nama);
                perintah.setString(3, lokasi);
                perintah.setInt(4, harga);
                perintah.setInt(5, tahun);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan"); 
                this.DUPLIKASIDATA=false;
            }
            
          
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
    }
    
    
    public void hapusWisata(String kode){
        
        try {
            String sqlHapus ="delete from wisata where KodeWisata = ?";
               
            
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setString(1, kode);
        
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil dihapus");
          
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
       
        
    }
    
    
    public void ubahWisata(String kode,String nama,String lokasi,int harga,int tahun){
        try {
            String sqlUbah ="UPDATE wisata SET NamaWisata=?, lokasi=?, harga=?, tahun=? WHERE KodeWisata=?";
                   
            
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
            perintah.setString(5, kode);
            perintah.setString(1, nama);
            perintah.setString(2, lokasi);
            perintah.setInt(3, harga);
            perintah.setInt(4, tahun);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil diubah");
          
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }    

}
