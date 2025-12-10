public class batalla {
    public static void main(String[] args) {
        
        heroe luffy = new heroe("luffy", 30, 200);
        villano lucci = new villano("lucci", 20, 150);


        System.out.println("comienza la batalla entre "+luffy.getNombre()+ " y "+lucci.getNombre()+"\n");


        //turno 1

        luffy.atacar(lucci);
        luffy.atacar(lucci);
        luffy.atacar(lucci);
        lucci.mostrarEstado();

        //turno 2

        lucci.despertar();
        lucci.mostrarEstado();
        lucci.atacar(luffy);
        lucci.atacar(luffy);
        luffy.mostrarEstado();

        //turno 3
        luffy.transformar();
        luffy.mostrarEstado();
        luffy.atacar(lucci);
        lucci.mostrarEstado();

        //turno 4
        luffy.gomuGomu(lucci);
        lucci.mostrarEstado();

        //turno 5
        lucci.dedosBala(luffy);
        luffy.mostrarEstado();

        //resultado final
        System.out.println("\n Resultado Final");
        luffy.mostrarEstado();
        lucci.mostrarEstado();

        if (luffy.estaVivo() && !lucci.estaVivo()) {

            System.out.println(luffy.getNombre()+" Ha ganado la batalla!");
        }
         else if (lucci.estaVivo() && !luffy.estaVivo()) {
            System.out.println(lucci.getNombre()+" Ha ganado la batalla!");
        } 
        else{
            System.out.println("ambos siguen luchando");
        }
        
    }
    
}
