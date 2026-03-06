
 //la empresa yamahita tiene un problema con uno de los servidores el cual tenia los parametros 
//de 45 registros y necesita saber nombre, precio y cantidad del producto que tiene el precio mas elevado, 
//pero dado a la caida del servidor solo se conoce el nombre. cree un programa que solucione la situacion

// OJO: Si tenías una línea con "package algo;", déjala aquí arriba de todo.

public class PrincipalYamaha {

    public static void main(String[] args) {
        MetodosYamaha M = new MetodosYamaha();
        
        System.out.println(" PUNTO 1 RECUPERACCION ARCHIVO ");
        
        
        ProductoYamaha[] inventario = M.GenerarDatosPrueba();
        
        System.out.println("\n base de datos restaurada");
        
     
        ProductoYamaha masCostoso = M.BuscarProductoMasCostoso(inventario);

    
        System.out.println(" PRODUCTO MÁS COSTOSO");
        
        System.out.println("Nombre   : " + masCostoso.getNombre());
        System.out.println("Precio   : $" + masCostoso.getPrecio());
        System.out.println("Cantidad : " + masCostoso.getCantidad() + " unidades");

    }
}


class MetodosYamaha {

    public ProductoYamaha[] GenerarDatosPrueba() {
        ProductoYamaha[] registros = new ProductoYamaha[3];
        System.out.println("DATOS DE PRUEBA");

        ProductoYamaha p1 = new ProductoYamaha();
        p1.setNombre("Casco");
        p1.setPrecio(150000);
        p1.setCantidad(10);
        registros[0] = p1; 

        ProductoYamaha p2 = new ProductoYamaha();
        p2.setNombre("Llanta");
        p2.setPrecio(350000); 
        p2.setCantidad(5);
        registros[1] = p2; 

        ProductoYamaha p3 = new ProductoYamaha();
        p3.setNombre("Espejo");
        p3.setPrecio(45000);
        p3.setCantidad(20);
        registros[2] = p3; 
        
        return registros;
    }

    public ProductoYamaha BuscarProductoMasCostoso(ProductoYamaha[] registros) {
        ProductoYamaha productoMasCaro = registros[0];
        
        for (int i = 1; i < registros.length; i++) {
            if (registros[i].getPrecio() > productoMasCaro.getPrecio()) {
                productoMasCaro = registros[i];
            }
        }
        return productoMasCaro;
    }
}


class ProductoYamaha {
    private String nombre;
    private double precio;
    private int cantidad;

    public ProductoYamaha() {}

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }
    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }
}