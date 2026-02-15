package creational.builder;

public class BuilderMain {
    public static void main(String[] args) {
        Computer computer = new Computer.ComputerBuilder()
                .hdd("500 GB")
                .ram("2 GB")
                .graphicsCardEnabled(true)
                .bluetoothEnabled(true)
                .build();

        System.out.println("Computer HDD: " + computer.getHDD());
        System.out.println("Computer RAM: " + computer.getRAM());
        System.out.println("Graphics Card Enabled: " + computer.isGraphicsCardEnabled());
        System.out.println("Bluetooth Enabled: " + computer.isBluetoothEnabled());

        GenericPost post = GenericPost.builder()
                .title("Builder Pattern in Java")
                .text("This is an example of the Builder design pattern in Java.")
                .category("Design Patterns")
                .build();

        System.out.println("Post Title: " + post.getTitle());
        System.out.println("Post Text: " + post.getText());
        System.out.println("Post Category: " + post.getCategory());
    }
}
