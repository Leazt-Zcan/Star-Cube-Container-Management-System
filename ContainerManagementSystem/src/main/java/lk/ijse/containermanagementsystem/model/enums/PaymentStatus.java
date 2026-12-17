package lk.ijse.containermanagementsystem.model.enums;

public enum PaymentStatus {
    UNPAID{
        @Override
        public String getName() {
            return "Unpaid";
        }
        
    },
    
    PARTIAL{
        @Override
        public String getName() {
            return "Partial";
        }
        
    },
    
    PAID{
        @Override
        public String getName() {
            return "Paid";
        }
        
    };
    
    public abstract String getName();

    @Override
    public String toString() {
        return getName();
    }
    
    
}
