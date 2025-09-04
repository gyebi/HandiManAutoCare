package com.example.handimanautocare

    enum class ServiceCategory(val label: String, val basePrice: Int) {
        TOWING("Towing", 120),
        JUMP_START("Jump-start", 60),
        TIRE_CHANGE("Tire change", 50),
        FUEL("Fuel delivery", 45),
        LOCKOUT("Lockout", 80)
    }
