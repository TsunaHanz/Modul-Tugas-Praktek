package ModulTugasPraktek;

import java.util.ArrayList;

public interface CRUDLaundryAkhir {
    // Menyimpan data laundry
    public void simpan(LaundryAkhir laundry);

    // Mengubah data laundry
    public void ubah(LaundryAkhir laundry);

    // Menghapus data laundry
    public void hapus(int idTransaksi);

    // Mencari data laundry berdasarkan ID
    public LaundryAkhir cari(int idTransaksi);

    // Menampilkan seluruh data laundry
    public ArrayList<LaundryAkhir> tampilSemua();
}
