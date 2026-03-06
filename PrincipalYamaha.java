
 //la empresa yamahita tiene un problema con uno de los servidores el cual tenia los parametros 
//de 45 registros y necesita saber nombre, precio y cantidad del producto que tiene el precio mas elevado, 
//pero dado a la caida del servidor solo se conoce el nombre. cree un programa que solucione la situacion



import java.util.Scanner; 



public class PrincipalYamaha {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
      
        System.out.print("Ingrese la dimensión (n) para la matriz : ");
        int n = sc.nextInt();
        
        MetodosYamaha M = new MetodosYamaha();
        
   
        
       
        ProductoYamaha[][] inventario = M.ReconstruirBaseDeDatos(n, sc);
        
 
        
       
        ProductoYamaha masCostoso = M.BuscarProductoMasCostoso(inventario);
        
       
        System.out.println("PRODUCTO MÁS COSTOSO");
   
        System.out.println("Nombre   : " + masCostoso.getNombre());
        System.out.println("Precio   : $" + masCostoso.getPrecio());
        System.out.println("Cantidad : " + masCostoso.getCantidad() + " unidades");
    
    }
}


class MetodosYamaha {

   
    public ProductoYamaha[][] ReconstruirBaseDeDatos(int n, Scanner sc) {
  
        ProductoYamaha[][] m = new ProductoYamaha[n][n];
        
        System.out.println("\n RECUPERAR");
        System.out.println("Por favor, ingrese el nombre recuperado y complete los datos.\n");
        
        
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                
                ProductoYamaha p = new ProductoYamaha();
                
                System.out.println("Registro en Fila " + i + ", Columna " + j + ":");
                
                System.out.print("Nombre del producto recuperado: ");
                p.setNombre(sc.next());
                
                System.out.print("Reingrese el precio perdido: ");
                p.setPrecio(sc.nextDouble());
                
                System.out.print("Reingrese la cantidad en stock: ");
                p.setCantidad(sc.nextInt());
                
                m[i][j] = p; 
                
            }
        }
        
        return m;
    }

    
    public ProductoYamaha BuscarProductoMasCostoso(ProductoYamaha[][] m) {
        
        ProductoYamaha productoMasCaro = m[0][0];
        
      
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[0].length; j++) {
           
                if (m[i][j].getPrecio() > productoMasCaro.getPrecio()) {
                    
                    productoMasCaro = m[i][j];
                }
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