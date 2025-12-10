public class villano extends personaje {

    public villano (String nombre, int poder, int vida){
        super(nombre, poder, vida);
    }

    public void despertar(){
        System.out.println(getNombre()+ " activa el modo despertar");
        setPoder(getPoder()+70);
        setVida(getVida()+800);
    }

   public void dedosBala(personaje enemigo){
        System.out.println(getNombre()+" ataca con el gomu gomu no inflingiendo daño a "+ enemigo.getNombre());
        enemigo.setVida(enemigo.getVida()-200);
        
    }
    
}
