package lk.ijse.containermanagementsystem.model.enums;

public enum MovementType {
    MOVED{
        @Override
        public String getName() {
            return "Moved";
        }
        
    },
    
    RECIEVED{
        @Override
        public String getName() {
            return "Recieved";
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
