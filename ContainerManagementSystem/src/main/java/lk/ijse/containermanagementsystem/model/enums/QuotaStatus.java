package lk.ijse.containermanagementsystem.model.enums;

public enum QuotaStatus {
    DRAFT {
        @Override
        public String getName() {
            return "Draft";
        }

    },
    
    ACCEPTED {
        @Override
        public String getName() {
            return "Accepted";
        }

    },
    
    REJECTED {
        @Override
        public String getName() {
            return "Rejected";
        }

    },
    
    CONVERTED {
        @Override
        public String getName() {
            return "Converted";
        }
        
    };

    public abstract String getName();

    @Override
    public String toString() {
        return getName();
    }
}
