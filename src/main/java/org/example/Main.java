package org.example;

class Computer {
    private final int ram;
    private final int storage;
    private final String gpu;
    private final String cpu;
    private final int powerSupply;

    private Computer(Builder builder) {
        this.ram = builder.ram;
        this.storage = builder.storage;
        this.gpu = builder.gpu;
        this.cpu = builder.cpu;
        this.powerSupply = builder.powerSupply;
    }

    public int getRam() { return ram; }
    public int getStorage() { return storage; }
    public String getGpu() { return gpu; }
    public String getCpu() { return cpu; }
    public int getPowerSupply() { return powerSupply; }

    @Override
    public String toString() {
        return "Computer {" +
                "RAM=" + ram + " GB, " +
                "Storage=" + storage + " GB, " +
                "GPU='" + gpu + "', " +
                "CPU='" + cpu + "', " +
                "Power Supply=" + powerSupply + " W" +
                '}';
    }

    public static class Builder {
        private int ram;
        private int storage;
        private String gpu;
        private String cpu;
        private int powerSupply;

        public Builder ram(int ram) {
            this.ram = ram;
            return this;
        }

        public Builder storage(int storage) {
            this.storage = storage;
            return this;
        }

        public Builder gpu(String gpu) {
            this.gpu = gpu;
            return this;
        }

        public Builder cpu(String cpu) {
            this.cpu = cpu;
            return this;
        }

        public Builder powerSupply(int powerSupply) {
            this.powerSupply = powerSupply;
            return this;
        }

        public Computer build() {
            return new Computer(this);
        }
    }
}
public class Main {
    public static void main(String[] args) {
        Computer gamingRig = new Computer.Builder()
                .ram(32)
                .storage(1024)
                .gpu("NVIDIA RTX 4090")
                .cpu("Intel i9-14900K")
                .powerSupply(850)
                .build();

        Computer officePC = new Computer.Builder()
                .ram(16)
                .storage(512)
                .gpu("Integrated Intel Iris")
                .cpu("Intel i5-12400F")
                .powerSupply(500)
                .build();

        System.out.println("Gaming Rig: " + gamingRig);
        System.out.println("Office PC: " + officePC);
    }
}

