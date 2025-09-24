
 
import java.util.Scanner;
public class KHACHHANG {
    private String maKH;
    private String tenKH;
    private String SDT;
    private String diaChi;

    public KHACHHANG(){
        maKH = " ";
        tenKH = " ";
        SDT = " ";
        diaChi = " ";
    }
    public KHACHHANG(String maKH, String tenKH, String SDT, String diaChi) {
        this.maKH = maKH;
        this.tenKH = tenKH;
        this.SDT = SDT;
        this.diaChi = diaChi;
    }
    public KHACHHANG(KHACHHANG kh){
        this.maKH = kh.maKH;
        this.tenKH = kh.tenKH;
        this.SDT = kh.SDT;
        this.diaChi = kh.diaChi;
    }
    public String getMaKH(){
        return maKH;
    }
    public void setMaKH(String maKH){
        this.maKH = maKH;
    }
    public String getTenKH(){
        return tenKH;
    }
    public void setTenKH(String tenKH){
        this.tenKH = tenKH;
    }
    public String getSDT(){
        return SDT;
    }
    public void setSDT(String SDT){
        this.SDT = SDT;
    }
    public String getDiaChi(){
        return diaChi;
    }
    public void setDiaChi(String diaChi){
        this.diaChi = diaChi;
    }
    public void nhap(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap ma khach hang: ");
        maKH = sc.nextLine();
        System.out.print("Nhap ten khach hang: ");
        tenKH = sc.nextLine();
        System.out.print("Nhap so dien thoai: ");
        SDT = sc.nextLine();
        System.out.print("Nhap dia chi: ");
        diaChi = sc.nextLine();
    }
    public void xuat(){
        System.out.println("\nMa khach hang:" + maKH + "\nTen khach hang: " + tenKH + "\nSo dien thoai: " + SDT + "\nDia chi: " + diaChi);
    }
}


