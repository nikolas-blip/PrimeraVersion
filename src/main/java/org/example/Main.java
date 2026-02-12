public class Main {

    public static void main(String[] args) {

        Pedido pedido = new Pedido(1);

        Producto p1 = new Producto("Laptop", 1200, 1);
        Producto p2 = new Producto("Mouse", 25, 2);

        pedido.agregarProducto(p1);
        pedido.agregarProducto(p2);

        System.out.println(pedido);
    }
}
