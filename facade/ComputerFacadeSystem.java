public class ComputerFacadeSystem {
    private CPUUnit cpu = new CPUUnit();
    private MemoryUnit memory = new MemoryUnit();
    private HardDriveUnit disk = new HardDriveUnit();

    public void startComputer() {
        cpu.start();
        memory.load();
        disk.read();
    }
}
