package com.wigellrental;

import java.util.*;

public class MemberRegistry {

    private final Map<String, Member> members = new HashMap<>();

    public void addMember(Member member) {
        members.put(member.getId(), member);
        System.out.println("Medlem tillagd: " + member.getName());
    }
    public Member getMemberById(String id) {
        return members.get(id);
    }
    public Member findMemberByName(String name) {
        for (Member m : members.values()) {
            if (m.getName().equalsIgnoreCase(name)) {
                return m;
            }
        }
        return null;
    }
    public void updateMember(String id, String newName, String newLevel) {
        Member member = members.get(id);
        if (member == null) {
            System.out.println("Ingen medlem hittades med id: " + id);
            return;
        }

        if(!newLevel.equalsIgnoreCase("standard") &&
                !newLevel.equalsIgnoreCase("student") &&
                !newLevel.equalsIgnoreCase("senior")) {
            System.out.println("Ogiltig nivå. Använd Standard, Student eller Senior.");
            return;
        }

        member.setName(newName);
        member.setLevel(newLevel);
        System.out.println("Medlem uppdaterad: " + member);
    }
    public void listAllMembers() {
        System.out.println("Alla medlemmar:");
        if(members.isEmpty()) {
            System.out.println("Inga medlemmar registrerade ännu");
        } else {
            for (Member m : members.values()) {
                System.out.println(m);
            }
        }
    }
}
