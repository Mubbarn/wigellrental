package com.wigellrental;

import java.util.*;

public class MembershipService {
    private final MemberRegistry memberRegistry;

    public MembershipService(MemberRegistry memberRegistry) {
        this.memberRegistry = memberRegistry;
    }

    public void showMemberStatus(String memberId) {
        Member member = memberRegistry.getMemberById(memberId);
        if (member == null) {
            System.out.println("Ingen medlem med ID " + memberId);
            return;
        }
        System.out.println("Medlem: " + member.getName() + " (" + member.getId() + ")");
        System.out.println("Status: " + member.getLevel());
    }

    public void changeMemberStatus(String memberId, String newLevel) {
        Member member = memberRegistry.getMemberById(memberId);
        if (!newLevel.equalsIgnoreCase("standard") &&
                !newLevel.equalsIgnoreCase("student") &&
                !newLevel.equalsIgnoreCase("senior")) {
            System.out.println("Ogiltig nivå. Använd Standard, Student eller Senior.");
            return;
        }
        if (member == null) {
            System.out.println("Ingen medlem med ID " + memberId);
            return;
        }

        member.setLevel(newLevel);
        System.out.println("Medlemsstatus uppdaterad till: " + newLevel);
    }

    public PricePolicy getPolicyFor(Member member) {
        return switch (member.getLevel().toLowerCase()) {
            case "student" -> new StudentPricePolicy();
            case "senior" -> new SeniorPricePolicy();
            default -> new StandardPricePolicy();
        };
    }
}