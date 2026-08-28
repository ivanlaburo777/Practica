
package practica;

import java.util.ArrayList;

public class Operaciones 
{

    static float promedio(ArrayList<Float> lista)
    {
        float suma = 0;
        for(int i = 0; i < lista.size(); i++)
        {
            suma += lista.get(i);         
        }
        
        return suma/lista.size();
    }
    
    
    static float maximo(ArrayList<Float> lista)
    {
        float max = lista.get(0);
        for(int i = 0; i < lista.size(); i++)
        {
            if (max <= lista.get(i))
            {
                max = lista.get(i);
            }
            
        }
        
        return max;
    }

    static float minimo(ArrayList<Float> lista)
    {
        float min = lista.get(0);
        for(int i = 0; i < lista.size(); i++)
        {
            if (min >= lista.get(i))
            {
                min = lista.get(i);
            }
            
        }
        
        return min;
    }
    
    
}
