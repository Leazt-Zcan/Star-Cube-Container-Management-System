package lk.ijse.containermanagementsystem.model.enums;

public enum ContainerStatus {
    AVAILABLE{
        @Override
        public String getName() {
            return "Available";
        }
    },
    
    RESERVED{
        @Override
        public String getName() {
            return "Reserved";
        }
    },
    
    SOLD{
        @Override
        public String getName() {
            return "Sold";
        }
    };
    
    public abstract String getName();

    @Override
    public String toString() {
        return getName();
    }
    
    
}
