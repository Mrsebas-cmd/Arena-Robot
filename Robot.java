public class Robot {
    String nombre;
    Integer energia;
    Integer ataque;
    Integer reparaciones;

    public Robot(String nombre, Integer energia, Integer ataque){
        this.nombre = nombre;
        this.energia = energia;
        this.ataque = ataque;
        this.reparaciones = 2;
    }
    // METODO ATACAR
    public void atacar(Robot otro){
        otro.energia = otro.energia - this.ataque;
        System.out.println(this.nombre+" ataco a "+otro.nombre+", "+"le hizo "+this.ataque+" de daño y lo dejo con "+otro.energia);

    }
    // METODO REPARAR
    public void reparar (){
        if(this.reparaciones == 0){
            System.out.println(this.nombre+" No le quedan reparaciones");
        }else{
            this.energia = this.energia + 20;
            this.reparaciones = this.reparaciones -1;
            System.out.println("Se reparo 20 de energia y le queda "+this.reparaciones+ " intentos de reparacion ");
        }   
    }

    //METODO DE MOSTRAR ESTADO
    public void mostrarEstado (){
        System.out.println(this.nombre+" Tinene "+this.energia+" de energia, "+this.ataque+" de ataque y le quedan "+this.reparaciones+ " reparaciones");
    }

}

