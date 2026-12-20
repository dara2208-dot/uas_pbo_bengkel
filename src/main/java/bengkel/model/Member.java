package bengkel.model;

public class Member extends Pelanggan {
    private String noMember;

    public Member() { super(); }

    public Member(int id, String nama, String noHp, String noMember) {
        super(id, nama, noHp);
        setNoMember(noMember);
    }

    @Override
    public String getNoMember() { return noMember; }

    public void setNoMember(String noMember) {
        if (noMember == null || noMember.trim().isEmpty()) {
            throw new IllegalArgumentException("No member tidak boleh kosong");
        }
        this.noMember = noMember.trim();
    }

    @Override
    public double getDiskon() { return 0.10; }

    @Override
    public String getJenis() { return "MEMBER"; }
}