import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NhanVienServiceTest {
    public NhanVienService service;
    @BeforeEach
    public void setUp(){
        service = new NhanVienService();
        service.them(new NhanVien("nv01","long",19,1000f,"Cntt"));
    }
    public NhanVien t(int tuoi){
        return new NhanVien("nv01","long",tuoi,1000f,"Cntt");
    }



    @Test
    public void test_01(){
        NhanVien n = new NhanVien("nv01","long",19,1000f,"Cntt");
        service.them(n);
        assertEquals(1,service.getNv().size());
    }

    @Test
    public void test_03(){
        NhanVien n = new NhanVien("","long",19,1000f,"Cntt");
       assertThrows(IllegalArgumentException.class,()->service.sua(n));
    }
    @Test
    public void test_02(){
      boolean thucte =  service.sua(t(20));
        assertTrue(thucte);
        assertEquals(20,service.ttm("nv01").getTuoi());
    }

}