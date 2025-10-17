class weapon {
    var name: String = "Оружие"
    var damage: Int = 10
    var durability: Int = 100
    var type: String = "Обычное"

    fun upgrade(bouns: Int){
        damage += bouns
    }

    fun ShowInfo(){
        println(name)
        println(damage)
        println(durability)
        println(type)
    }
    fun use(){
        durability -= 10
        if (durability <= 0){
            durability = 0
            println("Оружие сломано!")
        }

    }
}