package creational.abuilder;

public class Laptop {
    private String brand;
    private String RAM;
    private String processor;
    private String storage;

    @Override
    public String toString() {
        return "Laptop{" +
                "brand='" + brand + '\'' +
                ", RAM='" + RAM + '\'' +
                ", processor='" + processor + '\'' +
                ", storage='" + storage + '\'' +
                '}';
    }

    private Laptop(LaptopBuilder builder) {
        this.brand = builder.brand;
        this.RAM = builder.RAM;
        this.processor = builder.processor;
        this.storage = builder.storage;
    }



    public String getBrand() {
        return brand;
    }

    public String getRAM() {
        return RAM;
    }

    public String getProcessor() {
        return processor;
    }

    public String getStorage() {
        return storage;
    }

    public static class LaptopBuilder
    {
        private String brand;
        private String RAM;
        private String processor;
        private String storage;

        LaptopBuilder()
        {

        }


        public LaptopBuilder brand(String brand)
        {
            this.brand=brand;
            return this;
        }

        public LaptopBuilder ram(String ram)
        {
            this.RAM=ram;
            return this;
        }
        public LaptopBuilder processor(String processor)
        {
            this.processor=processor;
            return this;
        }

        public LaptopBuilder storage(String storage)
        {
            this.storage=storage;
            return this;
        }




        public Laptop build()
        {
            return new Laptop(this);
        }
    }
}
