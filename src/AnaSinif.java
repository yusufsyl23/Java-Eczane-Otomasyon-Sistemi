public class AnaSinif {
    public static void main(String[] args) {
        // Ağacın kök düğümü
        İlac root = new İlac("Majezik", "Flurbiprofen", "Santa Farma", "Ağrı Kesici","2025-12-31", 9, 28.0);

        // İlaç ekleme
        // İlac (String isim,String etkenMadde,String marka,String kategori,String tarih,int stok,int KDV,double fiyat){	
        
        root.IlacEkle("Aferin", "Parasetamol", "Novartis", "Soğuk Algınlığı","2026-01-01", 8, 20.0);
        root.IlacEkle("Vicks", "Dekstrometorfan", "Bayer", "Soğuk Algınlığı","2026-06-15", 6, 18.5);
        root.IlacEkle("Dolorex", "Dekstrometorfan", "Sanofi", "Ağrı Kesici", "2024-06-15", 18, 35.0);
        root.IlacEkle("Nurofen", "Ibuprofen", "Reckitt Benckiser", "Ağrı Kesici","2025-12-31", 8, 25.0);
        root.IlacEkle("Rennie", "Kalsiyum Karbonat", "Bayer", "Mide Rahatlatıcı","2020-06-15", 10, 15.0);
        root.IlacEkle("Eroin", "Asetik Anhidrit", "Abuzer Kömürcü", "Türkish Airlines","2023-01-01", 18, 350.6);
        
        // Alfabetik sıralama
        System.out.println("\nAlfabetik Sıralama:");
        root.AlfabetikSirala();
        
        System.out.println();
        
        root.IlacEkle("Aferin", "Parasetamol", "Novartis", "Soğuk Algınlığı","2020-06-15", 8, 20.0);
        root.AlfabetikSirala();
       

        // Stok sıralama
        System.out.println("\nStok Sıralama:");
        root.StokSirala();

        // Fiyat sıralama 
        System.out.println("\nFiyat Sıralama:");
        root.FiyatSirala();

        // Etken madde sıralama
        System.out.println("\nEtken Madde Sıralama:");
        root.etkenMaddeSirala("Dekstrometorfan");

        // Marka sıralama
        System.out.println("\nMarka Sıralama:");
        root.MarkaSirala("Bayer");

        // Kategori sıralama   
        System.out.println("\nKategori Sıralama:");
        root.KategoriSirala("Ağrı Kesici");
        
        System.out.println("\nSon Kullanma Tarihi Sırala");
        root.tarihSirala("2025-12-30");

        // İlaç arama ve stok güncelleme
        System.out.println("\nStok Güncelleme:");
        root.StokGuncelle("Majezik", 120);
        root.AlfabetikSirala(); // Güncel stok kontrolü

        // İsim güncelleme
        System.out.println("\nİsim Güncelleme:");
        root.isimGuncelle("Aferin", "Aferin Plus");
        root.AlfabetikSirala(); // Güncel isim kontrolü
        
        İlac a = root.sorgu("Aferin Plus");
        System.out.println(a.isim + " İlacından " + a.stok + " tane bulunmakta");

        // İlaç silme
        System.out.println("\nİlaç Silme:");
        root.IlacSil(null, "Dolorex");
        root.AlfabetikSirala(); // Silinme sonrası kontrol
        
        İlac b = root.sorgu("Dolorex");
        if (b != null) {
        	System.out.println(a.isim + " İlacından " + a.stok + " tane bulunmakta");
        }
        else {
        	System.out.println("Bulunmuyor");
        }
        
        // Tükenen ilaçları silme   
        System.out.println("\nTükenen İlaçları Silme:");
        root.StokGuncelle("Rennie", 0); // Stok tükeniyor
        root.AlfabetikSirala();
        System.out.println();
        root.TukenenIlacSil(null);
        root.AlfabetikSirala();

        // Marka bazlı ilaç silme
        System.out.println("\nMarka Bazlı Silme:");
        root.MarkaSil(null, "Reckitt Benckiser");
        root.AlfabetikSirala();

        // Kategori bazlı ilaç silme
        System.out.println("\nKategori Bazlı Silme:");
        root.KategoriSil(null, "Soğuk Algınlığı");
        root.AlfabetikSirala();
    }
}
