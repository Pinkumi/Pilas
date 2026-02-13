public class Test {



    public static void main(String[] args) {
        System.out.println(invertirCadena("HOLA"));
        System.out.println(revisarSintaxis("{[{}]}"));
        System.out.println(revisarSintaxis("{[{})}"));
        System.out.println(revisarSintaxis("{[{}]}}"));
        System.out.println(revisarSintaxis("[][]{[](({})[])}"));

        int vals[] = {4,1,2,5,3,7,6};

        System.out.println(ordenarEnteros(vals));

    }
    public static String invertirCadena(String cadena){
        char cadArreglo[] = cadena.toCharArray();
        char[] cadFinal = new char[cadena.length()];
        Pila <Character> pilaCadena = new Pila<>(cadArreglo.length);
        for(int i = 0;i<cadena.length();i++){
            pilaCadena.push(cadArreglo[i]);
        }
        for(int i = 0;i<cadena.length();i++){
            cadArreglo[i]=pilaCadena.pop();
        }
        return new String(cadArreglo);
    }
    public static boolean revisarSintaxis(String cadena){
        char[] cadArreglo = cadena.toCharArray();
        Pila <Character> pila = new Pila<>(cadArreglo.length);
        for(int i = 0 ; i<cadArreglo.length;i++){
            if (cadArreglo[i]== '(' ||cadArreglo[i]== '[' ||cadArreglo[i]== '{' ) {
                pila.push(cadArreglo[i]) ;  
            }else if(cadArreglo[i]== ')' ||cadArreglo[i]== ']' ||cadArreglo[i]== '}'){
                if(pila.pila_vacia()) return false;
                switch(cadArreglo[i]){
                    case ')':
                        if(pila.pop() != '(') return false;
                        break;
                    case ']':
                        if(pila.pop() != '[') return false;

                        break;
                    case '}':
                        if(pila.pop() != '{') return false;

                        break;
                }

            }
        }
        return pila.pila_vacia();
    }
    public static Pila<Integer> ordenarEnteros(int[] numeros){
        Pila<Integer> pilaEntrada = new Pila<>(numeros.length);
        Pila<Integer> pilaTemporal = new Pila<>(numeros.length);
      //  int aux;
        for(int i=0;i<numeros.length;i++){
            pilaEntrada.push(numeros[i]);
        }
    while (!pilaEntrada.pila_vacia()) {
        int aux = pilaEntrada.pop();

        while (!pilaTemporal.pila_vacia() && pilaTemporal.getTope()>aux) {
            pilaEntrada.push(pilaTemporal.pop());
        }

        pilaTemporal.push(aux);
    }
        return pilaTemporal;
    }
    
}
