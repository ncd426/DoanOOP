import java.lang.reflect.Array;
import java.util.Arrays;

 
import java.util.Scanner;
public class DSKHACHHANG {
    private KHACHHANG[] ds;
    private int n;

    public DSKHACHHANG() {
        ds = new KHACHHANG[100];
        n = 0;
    }

    public DSKHACHHANG(KHACHHANG[] ds, int n) {
        this.ds = ds;
        this.n = n;
    }

    public KHACHHANG[] getDs() {
        return ds;
    }

    public void setDs(KHACHHANG[] ds) {
        this.ds = ds;
    }

    public int getN() {
        return n;
    }

    public void setN(int n) {
        this.n = n;
    }

    public void nhapDS() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap so luong khach hang: ");
        n = sc.nextInt();
        sc.nextLine(); 
        for (int i = 0; i < n; i++) {
            System.out.println("Nhap thong tin khach hang thu " + (i + 1) + ":");
            ds[i] = new KHACHHANG();
            ds[i].nhap();
        }
    }

    public void xuatDS() {
        System.out.println("Danh sach khach hang:");
        for (int i = 0; i < n; i++) {
            System.out.println("Khach hang thu " + (i + 1) + ":");
            ds[i].xuat();
        }
    }

    // them co tham so
    public void themKH(KHACHHANG kh){
        ds = Arrays.copyOf(ds, n + 1);
        ds[n] = kh;
        n++;
    }
    // them khong co tham so
    public void themKH(){
        ds = Arrays.copyOf(ds, n + 1);
        System.out.println("Them khach hang thu " + (n + 1) + ":");
        ds[n] = new KHACHHANG();
        ds[n].nhap();
        n++;
    }
    
    // sua KHACH HANG co tham so
    public void suaKH(String maKH, KHACHHANG kh){
        for(int i = 0; i < n; i++){
            if(ds[i].getMaKH().equals(maKH)){
                ds[i] = kh;
                System.out.println("Da sua thong tin khach hang co ma " + maKH);
                return;
            }
        }
        System.out.println("Khong tim thay khach hang co ma " + maKH);
    }
    // sua KHACH HANG khong co tham so
    public void suaKH(String maKH){
        for(int i = 0; i < n; i++){
            if(ds[i].getMaKH().equals(maKH)){
                System.out.println("Nhap thong tin moi cho khach hang co ma " + maKH + ":");
                ds[i].nhap();
                System.out.println("Da sua thong tin khach hang co ma " + maKH);
                return;
            }
        }
        System.out.println("Khong tim thay khach hang co ma " + maKH);
    }

    //xoa khach hang co tham so
    public void xoaKH(String maKH){
        for(int i = 0; i< n; i++){
            if(ds[i].getMaKH().equals(maKH)){
                for(int j = i; j < n - 1; j++){
                    ds[j] = ds[j + 1];
                }
                ds = Arrays.copyOf(ds, n - 1);
                n--;
                System.out.println("Da xoa khach hang co ma " + maKH);
                return;
            }
        }
        System.out.println("Khong tim thay khach hang co ma " + maKH);
    }
    //xoa khach hang khong co tham so
    public void xoaKH(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap ma khach hang can xoa: ");
        String maKH = sc.nextLine();
        for(int i = 0; i< n; i++){
            if(ds[i].getMaKH().equals(maKH)){
                for(int j = i; j < n - 1; j++){
                    ds[j] = ds[j + 1];
                }
                ds = Arrays.copyOf(ds, n - 1);
                n--;
                System.out.println("Da xoa khach hang co ma " + maKH);
                return;
            }
        }
        System.out.println("Khong tim thay khach hang co ma " + maKH);
    }
    //tim kiem khach hang co tham so
    public void timKH(String maKH){
        for(int i = 0; i < n; i++){
            if(ds[i].getMaKH().equals(maKH)){
                System.out.println("Thong tin khach hang co ma " + maKH + ":");
                ds[i].xuat();
                return;
            }
        }
        System.out.println("Khong tim thay khach hang co ma " + maKH);
    }
    //tim kiem khach hang khong co tham so
    public void timKH(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap ma khach hang can tim: ");
        String maKH = sc.nextLine();
        for(int i = 0; i < n; i++){
            if(ds[i].getMaKH().equals(maKH)){
                System.out.println("Thong tin khach hang co ma " + maKH + ":");
                ds[i].xuat();
                return;
            }
        }
        System.out.println("Khong tim thay khach hang co ma " + maKH);
    }
    public void sapXep(){
        for(int i = 0; i < n - 1; i++){
            for(int j = i + 1; j < n; j++){
                if(ds[i].getMaKH().compareTo(ds[j].getMaKH()) > 0){
                    KHACHHANG temp = ds[i];
                    ds[i] = ds[j];
                    ds[j] = temp;
                }
            }
        }
    }
}
 