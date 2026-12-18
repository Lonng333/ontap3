public class b1 {
    public int phiguie(int sogio){
        if (sogio <= 0 || sogio > 24)
            throw new IllegalArgumentException("so gio 0 hop le");
        if(sogio > 0 && sogio <= 2){
            return 5000;
        }
        if(sogio > 2 && sogio <= 8){
            return 10000;
        }
        if(sogio < 24 && sogio >= 8){
            return 20000;
        }
        return sogio;
    }
}
