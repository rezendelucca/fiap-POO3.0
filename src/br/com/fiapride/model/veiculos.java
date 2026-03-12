package br.com.fiapride.model;

public class veiculos {
    private String individuo;
    private String pl;
    private int gas;

    public veiculos(String individuo, String pl, int gas) {
        this.setIndividuo(individuo);
        this.setPl(pl);
        this.setGas(gas);
    }

        public void adicionar(int v) {
            this.gas += v;
        }

        public void gasta(double v) {
            this.gas -= v;
        }

        public String getIndividuo() {
        return this.individuo;
        }

        private void setIndividuo(String individuo) {
        this.individuo = individuo;
        }

        public String getPl() {
        return this.pl;
        }

        private void setPl(String pl) {
        this.pl = pl;
        }

        public int getGas() {
        return this.gas;
        }

        private void setGas(int gas) {
        this.gas = gas;
        }

}
