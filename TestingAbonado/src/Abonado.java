
public class Abonado {

    private String nombre;
    private int contrasena;
    public Abonado() {
    }

    public Abonado(String nombre, int contrasena) {
        this.nombre = nombre;
        this.contrasena = contrasena;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public int getContrasena() { return contrasena; }
    public void setContrasena(int contrasena) { this.contrasena = contrasena; }

   
    public boolean validarIngreso(int psw) {
        return this.contrasena == psw;
    }

  
    public void cambioPassword(String newPass) {
        this.contrasena = Integer.parseInt(newPass);
        System.out.println("Nuevo Pass> " + this.contrasena);
    }

   
    public void delay(int mili) {
        try {
            Thread.sleep(mili);
        } catch (InterruptedException e) {
            System.out.println("Delay de " + mili + " milisegundos");
        }
    }

   
    public boolean abonadosDiferentes(Abonado c2) {
        return !this.equals(c2);
    }

    @Override
    public String toString() {
        return "Abonado{nombre='" + nombre + "', contrasena=" + contrasena + "}";
    }
}
