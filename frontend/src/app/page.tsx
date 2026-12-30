const capabilities = [
  {
    title: "Endpoint registry",
    description: "Register destinations that should receive your events.",
    status: "Foundation",
  },
  {
    title: "Event delivery",
    description: "Accept events and deliver them asynchronously.",
    status: "Planned",
  },
  {
    title: "Delivery observability",
    description: "Inspect attempts, response codes, and delivery latency.",
    status: "Planned",
  },
];

export default function Home() {
  return (
    <main className="shell">
      <nav className="topbar">
        <div className="brand"><span className="brand-mark">R</span> relay</div>
        <span className="environment">LOCAL DEVELOPMENT</span>
      </nav>

      <section className="hero">
        <p className="eyebrow">WEBHOOK INFRASTRUCTURE</p>
        <h1>Know where every event goes.</h1>
        <p className="subtitle">
          Register webhook endpoints, deliver events reliably, and understand
          every delivery attempt from one place.
        </p>
        <div className="hero-actions">
          <span className="primary-action">Dashboard foundation</span>
          <span className="secondary-action">API · v1</span>
        </div>
      </section>

      <section className="section-heading">
        <div>
          <p className="eyebrow">PLATFORM OVERVIEW</p>
          <h2>Building blocks</h2>
        </div>
        <span className="muted">Early access · Local instance</span>
      </section>

      <section className="cards">
        {capabilities.map((item) => (
          <article className="card" key={item.title}>
            <div className="card-top">
              <span className="status-dot" />
              <span className="status">{item.status}</span>
            </div>
            <h3>{item.title}</h3>
            <p>{item.description}</p>
          </article>
        ))}
      </section>

      <footer>RELAY / WEBHOOK REGISTRY <span>Built for reliable event delivery.</span></footer>
    </main>
  );
}
