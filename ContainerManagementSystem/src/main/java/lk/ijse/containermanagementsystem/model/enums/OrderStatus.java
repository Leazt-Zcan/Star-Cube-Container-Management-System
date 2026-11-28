package lk.ijse.containermanagementsystem.model.enums;

public enum OrderStatus {
    
    RECIEVED{
        @Override
        public String getName() {
            return "Recieved";
        }
        
    },
    
    PENDING{
        @Override
        public String getName() {
            return "Pending";
        }
        
    };
    
    public abstract String getName();

    @Override
    public String toString() {
        return getName();
    }
    
    
}
