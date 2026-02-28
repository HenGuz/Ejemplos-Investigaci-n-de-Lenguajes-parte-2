module PruebaModulo where
import qualified Data.Map as Map

-- Ejemplo de lista
lista = "tigre" : ["leon", "jirafa", "elefante", "murcielago"]
lista2 = lista ++ ["gato", "perro", "capibara"]

-- Ejemplo de tupla
mascota = ("Perro", 8)

animal = fst mascota
edad = snd mascota

-- Ejemplo de mapa
estudiantes :: Map.Map String Int
estudiantes = Map.fromList
    [ ("Luis", 19)
    , ("María", 18)
    , ("Angél", 20)
    ]

-- Imprimir estructuras de datos
main :: IO ()
main = do
    print(null lista2)
    print(head lista)
    print(tail lista)
    print(length lista)
    print mascota
    print (animal)
    print (edad)