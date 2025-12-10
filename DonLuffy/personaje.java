public class personaje{
    private String nombre;
    private int poder;
    private int vida;

    public personaje (String nombre, int poder, int vida){
        this.nombre = nombre;
        this.poder = poder;
        this.vida = vida;
    }

    public void atacar(personaje enemigo){
        System.out.println(nombre+ " ataca a "+enemigo.nombre+ " causando "+poder+ " puntos de daño");
        if (enemigo.vida < 0) {
            enemigo.vida = 0;
            
        }
        enemigo.vida -= poder;

    }

    public void mostrarEstado(){
        System.out.println(nombre+" tiene "+vida+ " puntos de vida restantes");

    }
    public boolean estaVivo(){
        boolean estaVivito = true;
        if ( vida > 0) {
            estaVivito = true;
            
        }else{
            estaVivito =false;
        
        }
        return estaVivito;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public int getPoder() {
        return poder;
    }
    public void setPoder(int poder) {
        this.poder = poder;
    }

    public int getVida() {
        return vida;
    }
    public void setVida(int vida) {
        this.vida = vida;
    }
}