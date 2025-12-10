public class heroe extends personaje{
    public heroe(String nombre, int poder, int vida){
        super(nombre,poder,vida);
    }

    public void transformar(){
        System.out.println(getNombre()+ " se transforma en el Gear Five");
        setPoder(getPoder()+100);
        setVida(getVida()+1000);
    }

    public void gomuGomu(personaje enemigo){
        System.out.println(getNombre()+" ataca con el gomu gomu no inflingiendo daño a "+ enemigo.getNombre());
        enemigo.setVida(enemigo.getVida()-300);
        
    }
    
}
