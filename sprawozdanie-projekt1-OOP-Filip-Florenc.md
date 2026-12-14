## I. Dokumentacja projektu - Etap 1: "System rezerwacji pokoi w hostelu"
## II. Filip Florenc - grupa 1, semestr III
## III. Przedmiot - "Programowanie obiektowe"

## IV. Opis zadania do realizacji
Wybrany projekt to Projekt 1: System rezerwacji pokoi w hostelu. 
>Cel projektu: zbudować prosty system do zarządzania pokojami, gośćmi i rezerwacjami.

Plan realizacji projektu został podzielony na 5 tygodniowych etapów:
- **Tydzień 1 (Etap obecny):** utworzenie repozytorium na GitHubie, przygotowanie struktury pakietów (`hostel.domain`, `hostel.service`, `hostel.report`, `hostel.app`), klasy startowej `Main` oraz pierwszej encji `Guest` z walidacją danych.
- **Tydzień 2:** zamodelowanie abstrakcyjnej klasy `Room` oraz konkretnych typów pokoi (`SingleRoom`, `DormRoom`, `FamilyRoom`) wraz z walidacją liczby łóżek w konstruktorach.
- **Tydzień 3:** zdefiniowanie interfejsów `Bookable` oraz `Exportable` (eksport do CSV) i implementacja klasy `Reservation` łączącej gościa z pokojem oraz zakresem dat.
- **Tydzień 4:** stworzenie warstwy serwisowej (`ReservationService` do obsługi rezerwacji i anulowań oraz `ReportingService` do generowania raportów) i pokazanie polimorfizmu na kolekcji `List<Room>`.
- **Tydzień 5:** przygotowanie kompletnego scenariusza demonstracyjnego w `Main`, uzupełnienie pliku `README.md` o opis pakietów oraz utworzenie finalnego tagu wersji demo (`v1.0-demo`) w repozytorium Git.

## V. Technologie wykorzystane w zadaniu
- Java
- Git / GitHub

## VI. Realizacja zadania
<br>

#### 1. Kod Javy
W pierwszym etapie utworzyłem szkielet pakietów projektu, klasę uruchomieniową `Main` oraz klasę domenową `Guest`.

`Guest.java`
```java
package hostel.domain;

public class Guest {
    private final String fullName;
    private final String phone;

    public Guest(String fullName, String phone) 
    {
        if (fullName == null || fullName.isBlank()) 
        {
            throw new IllegalArgumentException("Imię i nazwisko nie może być puste");
        }
        if (phone == null || phone.isBlank()) 
        {
            throw new IllegalArgumentException("Numer telefonu nie może być pusty");
        }
        this.fullName = fullName;
        this.phone = phone;
    }

    public String getFullName() 
    {
        return fullName;
    }

    public String getPhone() 
    {
        return phone;
    }

    @Override
    public String toString() 
    {
        return fullName + " (tel. " + phone + ")";
    }
}
```

`Main.java`
```java
package hostel.app;

import hostel.domain.Guest;

public class Main {
    public static void main(String[] args) 
    {
        Guest guest = new Guest("Anna Nowak", "500-111-222");
        System.out.println("System rezerwacji hostelu - start projektu");
        System.out.println("Przykładowy gość: " + guest);
    }
}
```

#### 2. Zrzuty ekranu pokazujące wynik działania aplikacji/skryptu:
![w1](w1.png)

#### 2a. Struktura projektu/programu:
![s1](s1.png)

<br>

## VII. Dodatkowe informacje o zadaniu

#### 1. Repozytorium GitHub
- Link do repozytorium projekt:: [GitHub - hostel-reservation-system](https://github.com/filip-florenc/hostel-reservation-system.git)
- Zrealizowane commity w tym etapie: inicjalizacja repozytorium, dodanie struktury pakietów oraz klasy `Guest`.
