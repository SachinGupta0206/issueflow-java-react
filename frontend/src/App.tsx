import { FormEvent, useEffect, useState } from "react";

type Issue = {
  id: number; title: string; description: string;
  priority: "LOW" | "MEDIUM" | "HIGH" | "CRITICAL";
  status: "OPEN" | "IN_PROGRESS" | "RESOLVED" | "CLOSED";
  createdAt: string;
};
const initialForm = { title: "", description: "", priority: "MEDIUM", status: "OPEN" };

export default function App() {
  const [issues, setIssues] = useState<Issue[]>([]);
  const [form, setForm] = useState(initialForm);
  const [status, setStatus] = useState("");
  const [error, setError] = useState("");

  async function loadIssues() {
    const query = status ? `?status=${status}` : "";
    const response = await fetch(`/api/issues${query}`);
    if (!response.ok) throw new Error("Could not load issues. Is the API running?");
    const data = await response.json();
    setIssues(data.content ?? []);
  }

  useEffect(() => { loadIssues().catch(e => setError(e.message)); }, [status]);

  async function createIssue(event: FormEvent) {
    event.preventDefault();
    setError("");
    try {
      const response = await fetch("/api/issues", {
        method: "POST", headers: { "Content-Type": "application/json" },
        body: JSON.stringify(form)
      });
      if (!response.ok) throw new Error("Please check the form and try again.");
      setForm(initialForm);
      await loadIssues();
    } catch (e) { setError(e instanceof Error ? e.message : "Unexpected error"); }
  }

  return <main className="shell">
    <header><div><span className="eyebrow">ENGINEERING WORKSPACE</span><h1>IssueFlow</h1>
      <p>Track, prioritize, and resolve product issues.</p></div><span className="count">{issues.length} issues</span></header>
    <section className="layout">
      <form className="panel" onSubmit={createIssue}>
        <h2>Create issue</h2>
        <label>Title<input required maxLength={120} value={form.title}
          onChange={e => setForm({...form, title:e.target.value})} placeholder="e.g. Payment callback fails" /></label>
        <label>Description<textarea required maxLength={2000} value={form.description}
          onChange={e => setForm({...form, description:e.target.value})} placeholder="Describe the issue..." /></label>
        <label>Priority<select value={form.priority} onChange={e => setForm({...form, priority:e.target.value as typeof form.priority})}>
          {["LOW","MEDIUM","HIGH","CRITICAL"].map(x => <option key={x}>{x}</option>)}</select></label>
        <button type="submit">Create issue</button>
      </form>
      <section className="panel list">
        <div className="list-head"><h2>Issues</h2><select value={status} onChange={e => setStatus(e.target.value)}>
          <option value="">All statuses</option>{["OPEN","IN_PROGRESS","RESOLVED","CLOSED"].map(x => <option key={x}>{x}</option>)}
        </select></div>
        {error && <p className="error">{error}</p>}
        {issues.length === 0 ? <p className="empty">No issues found. Create your first issue.</p> :
          issues.map(issue => <article className="issue" key={issue.id}>
            <div><strong>#{issue.id} · {issue.title}</strong><p>{issue.description}</p>
              <small>{new Date(issue.createdAt).toLocaleString()}</small></div>
            <div className="tags"><span>{issue.priority}</span><span>{issue.status.replace("_"," ")}</span></div>
          </article>)}
      </section>
    </section>
  </main>;
}
