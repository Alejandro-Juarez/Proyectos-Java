
import java.util.ArrayList;
import java.util.Iterator;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Melvin Alejandro Fabián Juárez FJ21003
 */
public class Factura extends Comprobante {
        // Atributos
    private ArrayList<Producto> mProducto;
    private float total;
    private Cliente mCliente;
    
    // Constructor vacío
    public Factura() {}
    
    // Constructor con parámetros
    public Factura(char p_tipo, int p_numero, Fecha p_fecha, Cliente p_cliente) {
        super(p_tipo, p_numero, p_fecha);
        setmCliente(p_cliente);
        mProducto = new ArrayList<Producto>();
    }
    
    // Métodos Get y Set
    public float getTotal() {
        return total;
    }

    public void setTotal(float total) {
        this.total = total;
    }

    public ArrayList<Producto> getProducto() {
        return mProducto;
    }

    public void setProducto(ArrayList<Producto> mProducto) {
        this.mProducto = mProducto;
    }

    public Cliente getmCliente() {
        return mCliente;
    }

    public void setmCliente(Cliente mCliente) {
        this.mCliente = mCliente;
    }

    // Agrega un producto a la factura y actualiza el total
    public void agregarProducto(Producto p_producto) {
        mProducto.add(p_producto);
        setTotal(getTotal() + p_producto.getPrecio());
    }

    // Muestra toda la factura
    public void mostrarFactura() {
        System.out.printf("Tipo: %c, Numero: %d, Fecha: %02d/%02d/%d\n",
                getTipo(), getNumero(),
                getFecha().getDia(), getFecha().getMes(), getFecha().getAnyo());

        System.out.println("Cliente:");
        System.out.printf("Codigo: %d, Razon Social: %s\n", 
                mCliente.getCodigo(), mCliente.getRazonSocial());

        System.out.println("Productos:");
        mostrarProductos();

        System.out.printf("Total: %6.2f\n", getTotal());
    }
        // Muestra los productos agregados
    public void mostrarProductos() {
        Iterator<Producto> productoIter = mProducto.iterator();
        while (productoIter.hasNext()) {
            Producto elemento = productoIter.next();
            System.out.printf("Codigo: %d, Descripción: %s, Precio: %5.2f\n",
                    elemento.getCodigo(), elemento.getDescripcion(), elemento.getPrecio());
        }
    }
}
