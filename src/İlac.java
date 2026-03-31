import java.time.LocalDate;
import java.time.chrono.ChronoLocalDate;
import java.util.*;
import java.util.function.IntToDoubleFunction;

public class İlac {
	String isim;
    String etkenMadde;
    String marka;
    String kategori;
    String tarih;
    int stok;
    double fiyat;
    İlac sol;
    İlac sag;
    
	static TreeMap<String,List<Object>> sozluk = new TreeMap<>();
	
	İlac (String isim,String etkenMadde,String marka,String kategori,String tarih,int stok,double fiyat){	
		this.isim = isim;
        this.etkenMadde = etkenMadde;
        this.marka = marka;
        this.kategori = kategori;
        this.tarih = tarih;
        this.stok = stok;
        this.fiyat = fiyat;
        sol = null;
        sag = null;
        
        sozluk.put(isim, Arrays.asList(etkenMadde,marka,kategori,tarih,stok,fiyat));
	}
	// Veri Kaydetme
	void IlacEkle(String yeniIlac, String etkenMadde, String marka,String kategori,String tarih, int yeniStok, double fiyat) {
		
		if (sozluk.containsKey(yeniIlac)) {
			List<Object> mevcutListe = sozluk.get(yeniIlac);
			int toplamStok = (int) mevcutListe.get(4) + yeniStok;
			sozluk.put(yeniIlac, Arrays.asList(etkenMadde, marka,kategori,tarih,toplamStok, fiyat));
		}
		İlac tmp = sorgu(yeniIlac);
		if (tmp != null) {
			tmp.stok += yeniStok;
		}
		else {
			sozluk.put(yeniIlac, Arrays.asList(etkenMadde,marka,kategori,tarih,yeniStok,fiyat));
			if (isim.compareTo(yeniIlac) < 0) {
				if (sag == null) {
					sag = new İlac(yeniIlac,etkenMadde,marka,kategori,tarih,yeniStok,fiyat);
				}
				else {
					sag.IlacEkle(yeniIlac,etkenMadde,marka,kategori,tarih,yeniStok,fiyat);
				}
			}
			else {
				if (sol == null) {
					sol = new İlac(yeniIlac,etkenMadde,marka,kategori,tarih,yeniStok,fiyat);	
				}
				else {
					sol.IlacEkle(yeniIlac,etkenMadde,marka,kategori,tarih,yeniStok,fiyat);
				}
			}	
		}
	}
	
	İlac min (İlac dg) {
		
		İlac tmp = dg;
		while(tmp.sol != null) {
			tmp = tmp.sol;
		}
		return tmp;
	}
	
	void IlacSil(İlac ebeveyn, String sildeger) {
		
		if (isim.equals(sildeger)) {
			sozluk.remove(sildeger);
			
			// Silinecek değer yaprak düğüm
			if (sag == null && sol == null) {
				if (this == ebeveyn.sag) {
					ebeveyn.sag = null;
				}
				else {
					ebeveyn.sol = null;
				}
				return;
			}
			//Silinecek düğüm tek çocuklu
			if (sag == null) {
				if (this == ebeveyn.sag) {
					ebeveyn.sag = sol;
				}
				else {
					ebeveyn.sol = sol;
				}
			}
			else if (sol == null) {
				if (this == ebeveyn.sag) {
					ebeveyn.sag = sag;
				}
				else {
					ebeveyn.sol = sag;
				}
			}
			
			//İki çocuklu düğüm
			else {
				İlac minSag = min(sag);
	            // TreeMap'ten eski anahtarı kaldır ve yeni anahtarı ekle
	            sozluk.remove(sildeger);
	            sozluk.put(minSag.isim, Arrays.asList(minSag.etkenMadde,minSag.marka,minSag.kategori,minSag.tarih,minSag.stok,minSag.fiyat));

	            // Silinecek yaprak düğümü ağacın içinden çıkar
	            sag.IlacSil(this, minSag.isim);

	            // Bu düğümü güncelle
	            stok = minSag.stok;
	            isim = minSag.isim;
			}
		}
		else if (isim.compareTo(sildeger) > 0) {
		       if (sol == null) {
		           System.out.println("Silinecek değer bulunamadı.");
		           return;
		       }
		       sol.IlacSil(this,sildeger);
		   } 
		   else {
		       if (sag == null) {
		           System.out.println("Silinecek değer bulunamadı.");
		           return;
		       }
		       sag.IlacSil(this,sildeger);
		   }
	}
	//////////////////////////////////////////////////////////////////////////////
	void TukenenIlacSil(İlac ebeveyn) {
		if (sol != null) {
			sol.TukenenIlacSil(this);
		}
		
		if (stok == 0) {
			IlacSil(ebeveyn, isim);
		}
		
		if (sag != null) {
			sag.TukenenIlacSil(this);
		}
	}
	
	boolean tarihHesapla(İlac ilac) {
		
		LocalDate bugun = LocalDate.now();
		LocalDate skt = LocalDate.parse(ilac.tarih);
		
		if (skt.isAfter(bugun)) {
			return true;
		}
		return false;
	}
	
	void tarihiGecmisIlacSil(İlac ebeveyn) {
		if (sol != null) {
			sol.tarihiGecmisIlacSil(this);
		}
		if (tarihHesapla(this)) {
			IlacSil(ebeveyn, isim);
		}
		if (sag != null) {
			sag.tarihiGecmisIlacSil(this);
		}
		
	}
	
	void MarkaSil(İlac ebeveyn, String deger) {
		if (sol != null) {
			sol.MarkaSil(this,deger);
		}
		
		if (marka.equals(deger)) {
			IlacSil(ebeveyn, isim);
		}
		
		if (sag != null) {
			sag.MarkaSil(this,deger);
		}
	}
	// (String yeniIlac, String etkenMadde, String marka, int yeniStok, int KDVmiktarı, double fiyat)
	
	void EtkenMaddeSil(İlac ebeveyn, String madde) {
		if (sol != null) {
			sol.EtkenMaddeSil(this, madde);
		}
		
		if (etkenMadde.equals(madde)) {
			IlacSil(ebeveyn, isim);
		}
		
		if (sag != null) {
			sol.EtkenMaddeSil(this, madde);
		}
	}
	
	void KategoriSil(İlac ebeveyn, String segment) {
		if (sol != null) {
			sol.KategoriSil(this,segment);
		}
		
		if (kategori.equals(segment)) {
			IlacSil(ebeveyn, isim);
		}
		
		if (sag != null) {
			sag.KategoriSil(this,segment);
		}
	}
	
	//////////////////////////////////////////////////////////////////////////////////////////////////
	// İlaçları İsme Göre Sıralama 
	
	void AlfabetikSirala() {
		if (sol != null) {
			sol.AlfabetikSirala();
		} 
		
		System.out.println(isim + " : " + stok);
		
		if (sag != null) {
			sag.AlfabetikSirala();
		}
	
	}
	//sozluk.put(yeniIlac, Arrays.asList(etkenMadde, marka,kategori,tarih,toplamStok, fiyat));
	void StokSirala() {
		
		List<Map.Entry<String, List<Object>>> siraliStok = new ArrayList<>(sozluk.entrySet());
        siraliStok.sort((a, b) -> Integer.compare((int) a.getValue().get(4), (int) b.getValue().get(4))); 
        
        for (Map.Entry<String, List<Object>> stok : siraliStok) {
            System.out.println(stok.getKey() + " : " + stok.getValue().get(4));
        }
	}
	
	void FiyatSirala() {  
		
		List<Map.Entry<String, List<Object>>> siraliFiyat = new ArrayList<>(sozluk.entrySet());
        siraliFiyat.sort((a, b) -> Double.compare((Double) a.getValue().get(5), (Double) b.getValue().get(5))); 
        
        for (Map.Entry<String, List<Object>> tutar : siraliFiyat) {
        	System.out.println(tutar.getKey() + " : " + tutar.getValue().get(5));
        }
	}
	
	void etkenMaddeSirala(String aranan){
		
		List<Map.Entry<String, List<Object>>> siraliEtkenMadde = new ArrayList<>(sozluk.entrySet());
		siraliEtkenMadde.sort((a, b) -> ((String) a.getValue().get(0)).compareTo((String) b.getValue().get(0)));
		
		for (Map.Entry<String, List<Object>> madde : siraliEtkenMadde) {
			String etkenMadde = (String) madde.getValue().get(0);
			
			if (aranan == null || etkenMadde.contains(aranan)) {
				System.out.println(madde.getKey() + " : " + etkenMadde);
			}
		}
	}
	
	void MarkaSirala(String aranan){
		
		List<Map.Entry<String, List<Object>>> siraliMarka = new ArrayList<>(sozluk.entrySet());	
		siraliMarka.sort((a, b) -> ((String) a.getValue().get(1)).compareTo((String) b.getValue().get(1)));
		
		for (Map.Entry<String, List<Object>> firma : siraliMarka) {
			String istenilenmarka = (String) firma.getValue().get(1);
			
			if (aranan == null || istenilenmarka == aranan) {
				System.out.println(firma.getKey() + ": " + istenilenmarka);
			}
		}
	}
	
	void KategoriSirala(String aranan){   
		
		List<Map.Entry<String, List<Object>>> siraliKategori = new ArrayList<>(sozluk.entrySet());
		siraliKategori.sort((a, b) -> ((String) a.getValue().get(2)).compareTo((String) b.getValue().get(2)));
		
		for (Map.Entry<String, List<Object>> sınıf : siraliKategori) {
			String istenilenkategori = (String) sınıf.getValue().get(2);
			
			if(aranan == null || istenilenkategori == aranan) {
				System.out.println(sınıf.getKey() + ": " + istenilenkategori);
			}
		}
	}
	
	void tarihSirala(String aranan) {
	    List<Map.Entry<String, List<Object>>> siraliTarih = new ArrayList<>(sozluk.entrySet());
	    
	    // Tarihleri sıralama
	    siraliTarih.sort((a, b) -> {
	        LocalDate tarihA = LocalDate.parse((String) a.getValue().get(3));
	        LocalDate tarihB = LocalDate.parse((String) b.getValue().get(3));
	        return tarihA.compareTo(tarihB);
	    });
	    
	    // Aranan tarihi `LocalDate` olarak dönüştür
	    LocalDate arananTarih = null;
	    if (aranan != null) {
	        arananTarih = LocalDate.parse(aranan);
	    }

	    // Tarihleri yazdır
	    for (Map.Entry<String, List<Object>> entry : siraliTarih) {
	        String tarihStr = (String) entry.getValue().get(3);
	        LocalDate tarih = LocalDate.parse(tarihStr);
	        
	        if (arananTarih == null || tarih.isBefore(arananTarih)) {
	            System.out.println(entry.getKey() + " : " + tarihStr);
	        }
	    }
	}

//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	void StokGuncelle(String eleman,int yenistok) {
		
		İlac guncellenendugum = sorgu(eleman);
		if (guncellenendugum != null) {
			guncellenendugum.stok = yenistok;
			sozluk.put(eleman, Arrays.asList(etkenMadde,marka,kategori,tarih,yenistok,fiyat));
		}
		else {
			System.out.println("Böyle Bir İlaç Yok");
		}
	}
	
	void isimGuncelle(String eleman,String yeniisim) {
		
		İlac guncellenendugum = sorgu(eleman);
		if (guncellenendugum != null) {
			guncellenendugum.isim = yeniisim;
			sozluk.put(yeniisim, Arrays.asList(etkenMadde,marka,kategori,tarih,stok,fiyat));
		}
		else {
			System.out.println("Böyle Bir İlaç Yok");
		}
	}
	
	void fiyatGuncelle(String eleman,int yenifiyat) {
		
		İlac guncellenendugum = sorgu(eleman);
		if (guncellenendugum != null) {
			guncellenendugum.fiyat = yenifiyat;
			sozluk.put(eleman, Arrays.asList(etkenMadde,marka,kategori,tarih,stok,yenifiyat));
		}
		else {
			System.out.println("Böyle Bir İlaç Yok");
		}
	}
	
	void etkenMaddeGuncelle(String eleman,String yeniMadde) {
		
		İlac guncellenendugum = sorgu(eleman);
		if (guncellenendugum != null) {
			guncellenendugum.etkenMadde = yeniMadde;
			sozluk.put(eleman, Arrays.asList(yeniMadde,marka,kategori,tarih,stok,fiyat));
		}
		else {
			System.out.println("Böyle Bir İlaç Yok");
		}
	}
	
	void markaGuncelle(String eleman,String yeniMarka) {
		
		İlac guncellenendugum = sorgu(eleman);
		if (guncellenendugum != null) {
			guncellenendugum.marka = yeniMarka;
			sozluk.put(eleman, Arrays.asList(etkenMadde,yeniMarka,kategori,tarih,stok,fiyat));
		}
		else {
			System.out.println("Böyle Bir İlaç Yok");
		}
	}
	
	void kategoriGuncelle(String eleman,String yeniKategori) {
		
		İlac guncellenendugum = sorgu(eleman);
		if (guncellenendugum != null) {
			guncellenendugum.kategori = yeniKategori;
			sozluk.put(eleman, Arrays.asList(etkenMadde,marka,yeniKategori,tarih,stok,fiyat));
		}
		else {
			System.out.println("Böyle Bir İlaç Yok");
		}
	}
	
	void tarihGuncelle(String eleman,String yenitarih) {
		İlac guncellenendugum = sorgu(eleman);
		if (guncellenendugum != null) {
			guncellenendugum.tarih = yenitarih;
			sozluk.put(eleman, Arrays.asList(etkenMadde,marka,kategori,yenitarih,stok,fiyat));
		}
		else {
			System.out.println("Böyle Bir İlaç Yok");
		} 
	}

	// Sorgu
	
	 İlac sorgu(String eleman) {
		 if (isim.equals(eleman)) {
			 return this;
		 }
		 else {
			 if (isim.compareTo(eleman) < 0) {
				 if (sag != null) {
					 return sag.sorgu(eleman);
				 }
				 else {
					 return null;
				 }
			 }
			 else {
				 if (sol != null) {
					 return sol.sorgu(eleman);
				 }
				 else {
					 return null;
				 }
			 }
		 }
	 }
}
