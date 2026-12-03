package sinarmart;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.util.*;

public final class LocalQueue {
    private LocalQueue() {}
    private static Path file(int userId) {return Paths.get(System.getProperty("user.dir"),"localdata","pending_"+userId+".json");}
    private static String q(String s) {
        return "\""+s.replace("\\","\\\\").replace("\"","\\\"").replace("\n","\\n").replace("\r","\\r")+"\"";
    }
    public static synchronized void save(int userId, Collection<Transaksi> pending) {
        Path path=file(userId);
        try {
            Files.createDirectories(path.getParent());
            StringBuilder out=new StringBuilder("{\"version\":1,\"transactions\":[");
            boolean first=true;
            for(Transaksi t:pending) {
                if(!first)out.append(',');first=false;
                out.append("{\"no\":").append(q(t.getNomor())).append(",\"uuid\":").append(q(t.getKunciUnik()));
                out.append(",\"kasir\":").append(q(t.getKasir())).append(",\"waktu\":").append(q(t.getWaktu().toString()));
                out.append(",\"metode\":").append(q(t.getMetode())).append(",\"subtotal\":").append(t.getSubtotal());
                out.append(",\"diskon\":").append(t.getDiskon()).append(",\"total\":").append(t.getTotal());
                out.append(",\"nominal\":").append(t.getNominalBayar()).append(",\"kembalian\":").append(t.getKembalian());
                out.append(",\"shift_id\":").append(t.getShiftId()).append(",\"items\":[");
                boolean itemFirst=true;
                for(DetailTransaksi d:t.getDetail()) {
                    if(!itemFirst)out.append(',');itemFirst=false;
                    out.append("{\"kode\":").append(q(d.getKodeBarang())).append(",\"nama\":").append(q(d.getNamaBarang()));
                    out.append(",\"harga\":").append(d.getHargaSatuan()).append(",\"modal\":").append(d.getHargaBeli());
                    out.append(",\"jumlah\":").append(d.getJumlah()).append('}');
                }
                out.append("]}");
            }
            out.append("]}\n");
            Path tmp=path.resolveSibling(path.getFileName()+".tmp");
            Files.writeString(tmp,out.toString(),StandardCharsets.UTF_8);
            try {Files.move(tmp,path,StandardCopyOption.REPLACE_EXISTING,StandardCopyOption.ATOMIC_MOVE);}
            catch(java.nio.file.AtomicMoveNotSupportedException ex) {Files.move(tmp,path,StandardCopyOption.REPLACE_EXISTING);}
        } catch(IOException ex){throw new IllegalStateException("Gagal menyimpan transaksi lokal: "+ex.getMessage(),ex);}
    }
    @SuppressWarnings("unchecked")
    public static synchronized List<Transaksi> load(int userId) {
        Path path=file(userId);if(!Files.exists(path))return new ArrayList<>();
        try {
            Object value=new Parser(Files.readString(path,StandardCharsets.UTF_8)).parse();
            Map<String,Object> root=(Map<String,Object>)value;
            List<Transaksi> result=new ArrayList<>();
            for(Object obj:(List<Object>)root.get("transactions")) {
                Map<String,Object> r=(Map<String,Object>)obj;
                List<DetailTransaksi> items=new ArrayList<>();
                for(Object item:(List<Object>)r.get("items")) {
                    Map<String,Object> d=(Map<String,Object>)item;
                    items.add(new DetailTransaksi(str(d,"kode"),str(d,"nama"),num(d,"harga"),num(d,"modal"),(int)num(d,"jumlah")));
                }
                result.add(Transaksi.pulihkan(str(r,"no"),str(r,"uuid"),str(r,"kasir"),LocalDateTime.parse(str(r,"waktu")),items,
                    num(r,"subtotal"),num(r,"diskon"),num(r,"total"),str(r,"metode"),num(r,"nominal"),num(r,"kembalian"),
                    "MENUNGGU KIRIM",(int)num(r,"shift_id")));
            }
            return result;
        } catch(Exception ex){throw new IllegalStateException("File antrean lokal rusak; transaksi tidak boleh dibuang. Periksa "+path+" : "+ex.getMessage(),ex);}
    }
    private static String str(Map<String,Object> m,String key){return (String)m.get(key);}
    private static long num(Map<String,Object> m,String key){return ((Number)m.get(key)).longValue();}
    
    private static final class Parser {
        private final String s; private int i;
        Parser(String s){this.s=s;}
        Object parse() {Object v=value();ws();if(i!=s.length())throw new IllegalArgumentException("Ada karakter tambahan");return v;}
        void ws(){while(i<s.length()&&Character.isWhitespace(s.charAt(i)))i++;}
        char take(){return s.charAt(i++);}
        void need(char c){ws();if(i>=s.length()||take()!=c)throw new IllegalArgumentException("Diharapkan "+c+" posisi "+i);}
        Object value(){ws();if(i>=s.length())throw new IllegalArgumentException("JSON tidak lengkap");char c=s.charAt(i);
            if(c=='{')return object();if(c=='[')return array();if(c=='"')return string();
            if(c=='-'||Character.isDigit(c))return number();throw new IllegalArgumentException("Nilai JSON tidak dikenal posisi "+i);
        }
        Object object(){need('{');Map<String,Object> m=new LinkedHashMap<>();ws();if(i<s.length()&&s.charAt(i)=='}'){i++;return m;}
            do {String k=string();need(':');m.put(k,value());ws();if(i<s.length()&&s.charAt(i)=='}'){i++;break;}need(',');}while(true);return m;
        }
        Object array(){need('[');List<Object> a=new ArrayList<>();ws();if(i<s.length()&&s.charAt(i)==']'){i++;return a;}
            do {a.add(value());ws();if(i<s.length()&&s.charAt(i)==']'){i++;break;}need(',');}while(true);return a;
        }
        String string(){need('"');StringBuilder b=new StringBuilder();while(i<s.length()){char c=take();if(c=='"')return b.toString();
            if(c=='\\'){c=take();switch(c){case 'n'->c='\n';case 'r'->c='\r';case 't'->c='\t';case '\\','"'->{} default->throw new IllegalArgumentException("Escape salah");}}b.append(c);}
            throw new IllegalArgumentException("Teks JSON belum ditutup");
        }
        Number number(){int start=i;if(s.charAt(i)=='-')i++;while(i<s.length()&&Character.isDigit(s.charAt(i)))i++;
            return Long.parseLong(s.substring(start,i));}
    }
}
