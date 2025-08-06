//Object Class
public class Friend {
    String namaLengkap;
    String sekolah;
    char jenisKelamin;
    int umur;


    //constructor
    public Friend (String n,String s,int u, char j) {
        namaLengkap = n;
        sekolah =s;
        umur = u;
        jenisKelamin = j;
    }

    //method
    public void cetak() {
    System.out.println(namaLengkap);
    System.out.println(sekolah);
    System.out.println(umur + "tahun");
    System.out.println("jenisKelamin : "  + jenisKelamin);
}
}