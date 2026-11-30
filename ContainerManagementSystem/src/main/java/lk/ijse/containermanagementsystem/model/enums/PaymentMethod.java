package lk.ijse.containermanagementsystem.model.enums;

public enum PaymentMethod {
    
    CASH{
        @Override
        public String getName() {
            return "Cash";
        }
        
    },
    
    CARD{
        @Override
        public String getName() {
            return "Card";
        }
        
    },
    
    BANK_TRANSFER{
        @Override
        public String getName() {
            return "Bank Transfer";
        }
        
    },
    
    NONE {
        @Override
        public String getName() {
            return "None";
        }

    };
    
    public abstract String getName();

    @Override
    public String toString() {
        return getName();
    }
    
    
}
